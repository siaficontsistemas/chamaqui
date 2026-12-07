package com.helpdesk.helpdesk.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.helpdesk.helpdesk.domain.TicketMessage;

public interface TicketMessageRepository extends JpaRepository<TicketMessage, UUID> {

	@EntityGraph(attributePaths = {"author", "author.roles", "ticket"})
	List<TicketMessage> findByTicketIdOrderByCreatedAtAsc(UUID ticketId);

	@EntityGraph(attributePaths = {"author", "ticket", "ticket.requester", "ticket.requester.companyOwner"})
	List<TicketMessage> findByAuthorIdOrderByCreatedAtDesc(UUID authorId);

	// No author.roles here: a collection fetch + findFirst makes Hibernate load every message and page in memory (HHH90003004).
	@EntityGraph(attributePaths = {"author", "ticket"})
	Optional<TicketMessage> findFirstByTicketIdOrderByCreatedAtAsc(UUID ticketId);

	@EntityGraph(attributePaths = {"author", "ticket"})
	Optional<TicketMessage> findFirstByTicketIdOrderByCreatedAtDesc(UUID ticketId);

	Optional<TicketMessage> findFirstByTicketIdAndWhatsappMessageId(UUID ticketId, String whatsappMessageId);

	boolean existsByTicketId(UUID ticketId);

	long countByTicketId(UUID ticketId);
}
