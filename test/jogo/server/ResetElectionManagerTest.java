package jogo.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResetElectionManagerTest {

    private ResetElectionManager manager;

    @BeforeEach
    void setUp() {
        manager = new ResetElectionManager();
        // initVotes is called once per player connection (incrementally)
        manager.initVotes(1);
        manager.initVotes(2);
    }

    @Test
    void initialVotesAreZero() {
        assertFalse(manager.didPlayerVote(1));
        assertFalse(manager.didPlayerVote(2));
    }

    @Test
    void notReadyWhenNoVotesCast() {
        assertFalse(manager.isReadyToCallElection());
    }

    @Test
    void notReadyWhenOnlyOneVoteCast() {
        manager.addVote(1, true);
        assertFalse(manager.isReadyToCallElection());
    }

    @Test
    void readyWhenAllPlayerVoted() {
        manager.addVote(1, true);
        manager.addVote(2, true);
        assertTrue(manager.isReadyToCallElection());
    }

    @Test
    void electionPassesWhenBothVoteYes() {
        manager.addVote(1, true);
        manager.addVote(2, true);
        assertTrue(manager.callResetElection());
    }

    @Test
    void electionFailsWhenOneVotesNo() {
        manager.addVote(1, true);
        manager.addVote(2, false);
        assertFalse(manager.callResetElection());
    }

    @Test
    void electionFailsWhenBothVoteNo() {
        manager.addVote(1, false);
        manager.addVote(2, false);
        assertFalse(manager.callResetElection());
    }

    @Test
    void didPlayerVoteReturnsTrueAfterVoting() {
        manager.addVote(1, true);
        assertTrue(manager.didPlayerVote(1));
        assertFalse(manager.didPlayerVote(2));
    }

    @Test
    void resetElectionClearsAllVotes() {
        manager.addVote(1, true);
        manager.addVote(2, true);
        manager.resetElection();

        assertFalse(manager.didPlayerVote(1));
        assertFalse(manager.didPlayerVote(2));
        assertFalse(manager.isReadyToCallElection());
    }

    @Test
    void initVotesDoesNotShrinkExistingList() {
        manager.addVote(1, true);
        manager.initVotes(2);
        assertTrue(manager.didPlayerVote(1));
    }
}
