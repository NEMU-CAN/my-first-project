package com.huawei.classroom.student.h17;

/**
 * 兵工厂类，可以建造坦克
 */
public class WarFactory extends Building {

	public WarFactory(int x, int y) {
		super(x, y);
	}

	/**
	 * 建造坦克
	 */
	public GameObject building(EnumObjectType type) {
		GameObject obj = null;
		switch (type) {
		case heavyTank:
			obj = new HeavyTank(this.getX(), this.getY());
			break;
		case mediumTank:
			obj = new MediumTank(this.getX(), this.getY());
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
