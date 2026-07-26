package com.lagon.learning_coding;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SpawnStarCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        // ==========================================================
        // [실습 2] 띄어쓰기 뒤에 플레이어 이름을 적었는지 확인하기
        // /스폰의별 만 치고 이름을 안 적으면 에러가 납니다.
        // args.length (단어의 개수) 가 1보다 작으면 경고를 보냅니다.
        // ==========================================================
        if ( /* 조건문: args.length < 1 */ ) {
            sender.sendMessage("§c사용법: /스폰의별 [플레이어이름]");
            return true; // 여기서 명령어를 끝냄
        }

        // ==========================================================
        // [실습 3] 입력한 이름으로 서버에서 플레이어 찾기
        // args[0] 에는 유저가 타이핑한 플레이어 이름이 들어있습니다.
        // Bukkit.getPlayer(이름) 을 사용해 플레이어 데이터를 가져옵니다.
        // ==========================================================
        Player target = Bukkit.getPlayer(args[0]);

        if (target == null) {
            sender.sendMessage("§c해당 플레이어를 찾을 수 없습니다.");
            return true;
        }

        // ==========================================================
        // [실습 4] 네더의 별 아이템 만들고 이름 바꾸기!
        // 1. Material.NETHER_STAR 로 아이템(star)을 만듭니다.
        // 2. 아이템의 메타데이터(meta)를 꺼내서 이름을 "§e스폰의 별"로 바꿉니다.
        // 3. 변경된 메타데이터를 다시 아이템에 집어넣습니다.
        //
        // 힌트:
        // ItemStack star = new ItemStack(Material.NETHER_STAR);
        // ItemMeta meta = star.getItemMeta();
        // meta.setDisplayName("§e스폰의 별");
        // star.setItemMeta(meta);
        // ==========================================================

        // 아래에 아이템 생성 코드를 작성하세요:



        // ==========================================================
        // [실습 5] 완성된 아이템을 플레이어 인벤토리에 넣어주기
        // ==========================================================
        // 아래 코드를 완성하세요: (힌트: target.getInventory().addItem(star);)


        sender.sendMessage("§a" + target.getName() + "님에게 스폰의 별을 지급했습니다!");
        return true;
    }
}