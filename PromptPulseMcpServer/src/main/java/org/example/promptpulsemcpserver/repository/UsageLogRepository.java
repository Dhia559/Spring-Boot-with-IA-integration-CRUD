package org.example.promptpulsemcpserver.repository;


import org.example.promptpulsemcpserver.model.UsageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface UsageLogRepository extends JpaRepository<UsageLog, Long> {

    @Query("SELECT COALESCE(SUM(u.inputTokens + u.outputTokens), 0) FROM UsageLog u WHERE u.engineer.id = :engineerId AND u.used_at >= :startOfMonth AND u.used_at < :startOfNextMonth")
    Long consumedTokensThisMonth(
            @Param("engineerId") Long engineerId,
            @Param("startOfMonth") LocalDateTime startOfMonth,
            @Param("startOfNextMonth") LocalDateTime startOfNextMonth
    );
       /* List<UsageLog> findByEngineer(Engineer engineer);
        default int ConsumedTokensThisMonth(Engineer e ){
            int a = 0 ;
            for(UsageLog log : this.findByEngineer(e)){
               a = Integer.parseInt(log.getInputTokens()) + Integer.parseInt(log.getOutputTokens()) ;
            }
            return a;
        }**/

}
