package com.letterbox;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;
import net.runelite.client.config.Units;

@ConfigGroup(LetterboxConfig.GROUP)
public interface LetterboxConfig extends Config
{
	String GROUP = "letterbox";

	@Range(
		min = 200,
		max = 5000
	)
	@ConfigItem(
		keyName = "targetWidth",
		name = "Target width",
		description = "Width in pixels of the shrunken game play area. Clamped to the window size.",
		position = 1
	)
	default int targetWidth()
	{
		return 1200;
	}

	@Range(
		min = 200,
		max = 5000
	)
	@ConfigItem(
		keyName = "targetHeight",
		name = "Target height",
		description = "Height in pixels of the shrunken game play area. Clamped to the window size.",
		position = 2
	)
	default int targetHeight()
	{
		return 800;
	}

	@Range(
		min = 0,
		max = 100
	)
	@Units(Units.PERCENT)
	@ConfigItem(
		keyName = "horizontalPosition",
		name = "Horizontal position",
		description = "Where the play area sits left to right: 0% = left edge, 50% = centered,"
			+ " 100% = right edge (next to the side panel).",
		position = 3
	)
	default int horizontalPosition()
	{
		return 50;
	}

	@Range(
		min = 0,
		max = 100
	)
	@Units(Units.PERCENT)
	@ConfigItem(
		keyName = "verticalPosition",
		name = "Vertical position",
		description = "Where the play area sits top to bottom: 0% = top edge, 50% = centered,"
			+ " 100% = bottom edge.",
		position = 4
	)
	default int verticalPosition()
	{
		return 50;
	}
}
