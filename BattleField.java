package com.huawei.classroom.student.h17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 战场管理类，负责初始化配置、创建玩家、创建游戏对象
 */
public class BattleField {
	private static List<Player> players = new ArrayList<Player>();
	/**
	 * 存储从配置文件读到的属性
	 * key: 对象类型名称 (如 "base", "heavyTank")
	 * value: Map包含 health, range, strength
	 */
	private static Map<String, Map<String, Integer>> props = new HashMap<String, Map<String, Integer>>();

	/**
	 * 从配置文件初始化各种战斗单元的属性
	 */
	public static void init(String fileName) throws IOException {
		props.clear();
		BufferedReader reader = new BufferedReader(new FileReader(fileName));
		String line;
		while ((line = reader.readLine()) != null) {
			line = line.trim();
			// 跳过空行和注释
			if (line.isEmpty() || line.startsWith("#")) {
				continue;
			}
			// 格式: typeName.property=value
			// 例如: base.health=1000
			String[] parts = line.split("=");
			if (parts.length != 2) {
				continue;
			}
			String key = parts[0].trim(); // 如 "base.health"
			int value = Integer.parseInt(parts[1].trim());

			String[] keyParts = key.split("\\.");
			if (keyParts.length != 2) {
				continue;
			}
			String typeName = keyParts[0]; // 如 "base"
			String property = keyParts[1]; // 如 "health"

			if (!props.containsKey(typeName)) {
				props.put(typeName, new HashMap<String, Integer>());
			}
			props.get(typeName).put(property, value);
		}
		reader.close();
	}

	/**
	 * 创建玩家
	 */
	public static void createPlayer(String name) {
		Player player = new Player(name);
		players.add(player);
	}

	/**
	 * 获取所有玩家
	 */
	public static List<Player> getAllPlayer() {
		return players;
	}

	/**
	 * 根据类型名获取配置文件中的属性Map
	 */
	public static Map<String, Integer> getProp(String typeName) {
		return props.get(typeName);
	}

	/**
	 * 初始化游戏对象的属性（从配置文件读取）
	 */
	public static void initGameObject(GameObject obj, EnumObjectType type) {
		String typeName = type.name();
		Map<String, Integer> prop = props.get(typeName);
		if (prop != null) {
			if (prop.containsKey("health")) {
				obj.setHealth(prop.get("health"));
			}
			if (prop.containsKey("range")) {
				obj.setRange(prop.get("range"));
			}
			if (prop.containsKey("strength")) {
				obj.setStrength(prop.get("strength"));
			}
		}
	}

	/**
	 * 创建游戏基地
	 */
	public static GameBase createGameBase(Player player, int x, int y) {
		GameBase base = new GameBase(x, y);
		// 从配置文件读取base属性
		Map<String, Integer> prop = props.get("base");
		if (prop != null) {
			if (prop.containsKey("health")) {
				base.setHealth(prop.get("health"));
			}
			if (prop.containsKey("range")) {
				base.setRange(prop.get("range"));
			}
			if (prop.containsKey("strength")) {
				base.setStrength(prop.get("strength"));
			}
		}
		base.setPlayer(player);
		player.addGameObject(base);
		return base;
	}

	/**
	 * 清空所有数据（用于测试重置）
	 */
	public static void clear() {
		players.clear();
		props.clear();
	}
}
