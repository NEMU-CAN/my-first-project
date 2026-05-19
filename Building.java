package com.huawei.classroom.student.h17;

/**
 * 建筑物基类，不可移动
 */
public class Building extends GameObject {

	public Building(int x, int y) {
		super(x, y);
		this.setStrength(0);
		this.setRange(0);
	}

	@Override
	public void move(int dx, int dy) {
		// 建筑物无法移动
	}

	@Override
	public void attack(GameObject target) {
		// 建筑物无攻击力
	}

	@Override
	public void attack() {
		// 建筑物不参与自动攻击
	}
}
