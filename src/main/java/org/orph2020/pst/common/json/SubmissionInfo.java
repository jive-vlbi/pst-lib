package org.orph2020.pst.common.json;

/*
 Minimal information about an active submission of an ObservingProposal to a
 proposal cycle. Attached to ProposalSynopsis so that clients can tell whether
 a proposal is currently locked (submitted) without extra queries.
 */

import java.util.Date;

public class SubmissionInfo {

    //submitted proposal id (db id of the SubmittedProposal, not the source proposal)
    public long submittedProposalId;

    //cycle id - the observing cycle the proposal was submitted to
    public long cycleId;

    //title of the observing cycle
    public String cycleTitle;

    //submission date
    public Date submissionDate;

    //the current review status
    public String status;


    public SubmissionInfo(long submittedProposalId, long cycleId, String cycleTitle,
                          Date submissionDate, String status)
    {
        this.submittedProposalId = submittedProposalId;
        this.cycleId = cycleId;
        this.cycleTitle = cycleTitle;
        this.submissionDate = submissionDate;
        this.status = status;
    }

    public SubmissionInfo() {}
}
