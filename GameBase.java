package com.huawei.classroom.student.h17;

/**
 * 基地类，可以建造兵营和兵工厂
 */
public class GameBase extends Building {

	public GameBase(int x, int y) {
		super(x, y);
	}

	/**
	 * 建造建筑物
	 */
	public Building building(EnumObjectType type, int x, int y) {
		Building building = null;
		if (type == EnumObjectType.barrack) {
			building = new Barrack(x, y);
		} else if (type == EnumObjectType.warFactory) {
			building = new WarFactory(x, y);
		}
		if (building != null) {
			// 从配置文件读取属性
			BattleField.initGameObject(building, type);
			building.setPlayer(this.getPlayer());
			this.getPlayer().addGameObject(building);
		}
		return building;
	}
}
