package com.lagon.learning_coding;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class HealCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        // ==========================================================
        // [실습 3] 플레이어 확인하기
        // 명령어를 친 대상(sender)이 '플레이어'가 맞는지 확인해야 합니다.
        // 힌트: 아래 if문의 괄호() 안에 조건을 완성하세요. (sender instanceof Player)
        // ==========================================================
        if ( /* 여기에 조건 작성 */ ) {
            sender.sendMessage("게임 내에서 플레이어만 사용할 수 있습니다.");
            return true;
        }

        // ==========================================================
        // [실습 4] 플레이어 변환 및 체력 회복
        // sender를 Player 형태로 변환하고, 체력을 꽉 채워(20.0) 봅시다!
        // 힌트 1: Player player = (Player) sender;
        // 힌트 2: player.setHealth(20.0);
        // ==========================================================

        // 여기에 실습 코드를 작성하세요:



        // ==========================================================
        // [실습 5] 성공 메시지 보내기
        // 플레이어에게 초록색(§a)으로 "체력이 모두 회복되었습니다!" 라고 보내봅시다.
        // 힌트: player.sendMessage("§a메시지내용");
        // ==========================================================

        // 여기에 실습 코드를 작성하세요:


        return true;
    }
}