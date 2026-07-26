package com.lagon.learning_coding;

import org.bukkit.plugin.java.JavaPlugin;

public final class Learning_coding extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("코딩 배우기 실습 플러그인이 켜졌습니다!");

        // ==========================================================
        // [실습 1] 명령어와 이벤트 리스너 등록하기
        // 우리가 만든 SpawnStarCommand 와 SpawnStarListener 가 작동하려면
        // 서버가 켜질 때 마인크래프트에 "이런 기능이 있어!" 라고 등록해야 합니다.
        //
        // 힌트 1 (명령어): getCommand("스폰의별").setExecutor(new SpawnStarCommand());
        // 힌트 2 (이벤트): getServer().getPluginManager().registerEvents(new SpawnStarListener(), this);
        // ==========================================================

        // 아래에 코드를 직접 타이핑해 보세요!


    }
}