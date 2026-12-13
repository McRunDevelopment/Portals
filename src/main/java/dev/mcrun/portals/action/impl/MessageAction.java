package dev.mcrun.portals.action.impl;

import dev.mcrun.portals.action.Action;
import dev.mcrun.portals.action.ActionContext;
import dev.mcrun.portals.action.ActionType;
import dev.mcrun.portals.util.MessageUtil;

/**
 * 向触发玩家发送一条带颜色代码的消息。
 *
 * @author ameessiaha
 */
public final class MessageAction implements Action {

    private final String text;

    public MessageAction(String text) {
        this.text = text;
    }

    @Override
    public String getType() {
        return ActionType.MESSAGE.getKey();
    }

    @Override
    public void execute(ActionContext context) {
        if (text != null && !text.isBlank()) {
            MessageUtil.send(context.getPlayer(), text);
        }
    }
}