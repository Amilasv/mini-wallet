package com.example.mini_wallet.Repository;

import com.example.mini_wallet.Entity.Transfer;
import com.example.mini_wallet.Entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    // İstifadəçinin göndərdiyi VƏ aldığı köçürmələr, ən yenisi birinci

    @EntityGraph(attributePaths = {"sender", "receiver"})
    List<Transfer> findBySenderOrReceiverOrderByCreatedAtDesc(User sender, User receiver);
}