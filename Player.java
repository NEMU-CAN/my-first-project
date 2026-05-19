package com.huawei.classroom.student.h17;

import java.util.ArrayList;
import java.util.List;

/**
 * 玩家类，每个玩家拥有名字和属于该玩家的所有游戏对象
 */
public class Player {
	private String name;
	private List<GameObject> gameObjects = new ArrayList<GameObject>();

	public Player(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void addGameObject(GameObject obj) {
		gameObjects.add(obj);
	}

	public List<GameObject> getGameObjects() {
		return gameObjects;
	}
}
