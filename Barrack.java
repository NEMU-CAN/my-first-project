package com.huawei.classroom.student.h17;

/**
 * 兵营类，可以训练士兵和军犬
 */
public class Barrack extends Building {

	public Barrack(int x, int y) {
		super(x, y);
	}

	/**
	 * 训练战斗单位
	 */
	public GameObject traing(EnumObjectType type) {
		GameObject obj = null;
		switch (type) {
		case rifleSoldier:
			obj = new RifleSoldier(this.getX(), this.getY());
			break;
		case RPGSoldier:
			obj = new RPGSoldier(this.getX(), this.getY());
			break;
		case dog:
			obj = new Dog(this.getX(), this.getY());
			break;
		default:
			break;
		}
		if (obj != null) {
			BattleField.initGameObject(obj, type);
			obj.setPlayer(this.getPlayer());
			this.getPlayer().addGameObject(obj);
		}
		return obj;
	}
}
