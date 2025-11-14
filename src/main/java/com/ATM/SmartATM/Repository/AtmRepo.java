package com.ATM.SmartATM.Repository;

import com.ATM.SmartATM.Model.CardDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtmRepo extends JpaRepository<CardDetails, Long> {
}
