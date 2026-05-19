package com.huawei.classroom.student.h17;

import java.util.List;

/**
 * 所有游戏对象的抽象基类
 */
public abstract class GameObject {
	private int health;
	private int range;
	private int strength;
	private int x;
	private int y;
	private Player player;
	private boolean destroyed = false;

	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

	public Player getPlayer() {
		return player;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getRange() {
		return range;
	}

	public void setRange(int range) {
		this.range = range;
	}

	public int getStrength() {
		return strength;
	}

	public void setStrength(int strength) {
		this.strength = strength;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public boolean isDestroyed() {
		return destroyed || health <= 0;
	}

	public void setDestroyed(boolean destroyed) {
		this.destroyed = destroyed;
	}

	public void move(int dx, int dy) {
		this.x = this.x + dx;
		this.y = this.y + dy;
	}

	/**
	 * 计算两点之间的距离
	 */
	public static double distance(int x1, int y1, int x2, int y2) {
		double t = (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
		return Math.sqrt(t);
	}

	/**
	 * 攻击指定对象
	 */
	public void attack(GameObject target) {
		if (this.isDestroyed() || target == null || target.isDestroyed()) {
			return;
		}
		double dis = distance(this.x, this.y, target.getX(), target.getY());
		if (dis > this.range) {
			return;
		}
		target.changeHealth(-this.strength);
	}

	/**
	 * 无参attack：自动寻找距离最近的非己方活着的对象进行攻击
	 */
	public void attack() {
		if (this.isDestroyed()) {
			return;
		}
		GameObject target = findNearestEnemy();
		if (target != null) {
			attack(target);
		}
	}

	/**
	 * 寻找距离最近的非己方且活着的对象
	 */
	private GameObject findNearestEnemy() {
		GameObject nearest = null;
		double minDist = Double.MAX_VALUE;
		List<Player> allPlayers = BattleField.getAllPlayer();
		for (Player p : allPlayers) {
			if (p == this.player) {
				continue; // 跳过己方
			}
			for (GameObject obj : p.getGameObjects()) {
				if (obj.isDestroyed()) {
					continue;
				}
				double dis = distance(this.x, this.y, obj.getX(), obj.getY());
				if (dis < minDist) {
					minDist = dis;
					nearest = obj;
				}
			}
		}
		return nearest;
	}

	/**
	 * 修改生命值
	 */
	public void changeHealth(int delta) {
		this.health = this.health + delta;
		if (this.health <= 0) {
			this.destroyed = true;
		}
	}

	@Override
	public String toString() {
		String typeName = this.getClass().getSimpleName();
		// 特殊处理，使类型名与EnumObjectType一致
		if (typeName.equals("RifleSoldier")) {
			typeName = "rifleSoldier";
		} else if (typeName.equals("RPGSoldier")) {
			typeName = "RPGSoldier";
		} else if (typeName.equals("HeavyTank")) {
			typeName = "heavyTank";
		} else if (typeName.equals("MediumTank")) {
			typeName = "mediumTank";
		} else if (typeName.equals("GameBase")) {
			typeName = "base";
		} else if (typeName.equals("Barrack")) {
			typeName = "barrack";
		} else if (typeName.equals("WarFactory")) {
			typeName = "warFactory";
		} else if (typeName.equals("Dog")) {
			typeName = "dog";
		}
		return "[" + player.getName() + "." + typeName + " live=" + !isDestroyed() + " x=" + x + " y=" + y + " health="
				+ health + "]";
	}
}
