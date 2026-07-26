package com.lagon.learning_coding;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class SpawnStarListener implements Listener {

    // ==========================================================
    // [실습 6] 우클릭으로 스폰 텔레포트 하기
    // 플레이어가 무언가와 상호작용(Interact)할 때 발동되는 이벤트입니다.
    // ==========================================================
    @EventHandler
    public void onPlayerRightClick(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        Action action = event.getAction();

        // 1. 우클릭(허공 또는 블록)을 했는지 확인
        if (action == Action.RIGHT_CLICK_AIR || action == Action.RIGHT_CLICK_BLOCK) {

            ItemStack item = event.getItem();

            // 2. 손에 든 아이템이 있고, 그게 네더의 별이고, 이름이 "§e스폰의 별" 인지 확인
            if (item != null && item.getType() == Material.NETHER_STAR && item.hasItemMeta()) {
                if (item.getItemMeta().getDisplayName().equals("§e스폰의 별")) {

                    // ==========================================================
                    // 3. 조건을 모두 통과했다면 플레이어를 월드의 스폰 지점으로 이동(Teleport)시킵니다.
                    // 힌트: player.teleport(player.getWorld().getSpawnLocation());
                    // ==========================================================

                    // 여기에 텔레포트 코드를 작성하세요:


                    player.sendMessage("§b스폰으로 이동되었습니다!");

                    // [선택 사항] 우클릭 시 아이템을 1개 소모하게 만들고 싶다면?
                    // item.setAmount(item.getAmount() - 1);
                }
            }
        }
    }

    // ==========================================================
    // [실습 7] 특별한 네더의 별로 신호기 조합 막기
    // 플레이어가 조합대에 아이템을 올렸을 때 발동되는 이벤트입니다.
    // ==========================================================
    @EventHandler
    public void onCraftBeacon(PrepareItemCraftEvent event) {
        // 1. 조합 결과물이 신호기(BEACON) 인지 확인
        if (event.getRecipe() != null && event.getRecipe().getResult().getType() == Material.BEACON) {

            // 2. 조합대에 올려진 9칸의 아이템(Matrix)을 하나씩 검사합니다.
            for (ItemStack item : event.getInventory().getMatrix()) {

                // 3. 재료 중에 이름이 "§e스폰의 별"인 가짜 네더의 별이 섞여 있다면?
                if (item != null && item.getType() == Material.NETHER_STAR && item.hasItemMeta()) {
                    if (item.getItemMeta().getDisplayName().equals("§e스폰의 별")) {

                        // ==========================================================
                        // [핵심] 조합 결과물(Result)을 공기(AIR)로 바꿔버려서 꺼낼 수 없게 만듭니다!
                        // 힌트: event.getInventory().setResult(new ItemStack(Material.AIR));
                        // ==========================================================

                        // 여기에 조합 차단 코드를 작성하세요:


                        break; // 별을 하나라도 찾았으면 더 이상 검사할 필요 없이 멈춤
                    }
                }
            }
        }
    }
}