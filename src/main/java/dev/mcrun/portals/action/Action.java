package dev.mcrun.portals.action;

/**
 * 传送门触发时可执行的动作。
 *
 * @author ameessiaha
 */
public interface Action {

    /**
     * 执行动作。
     *
     * @param context 动作上下文
     */
    void execute(ActionContext context);

    /**
     * 动作类型标识，用于日志。
     */
    String getType();
}