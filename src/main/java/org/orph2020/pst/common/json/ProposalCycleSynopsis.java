package org.orph2020.pst.common.json;

import org.ivoa.dm.proposal.management.Observatory;

import java.util.Date;

public class ProposalCycleSynopsis {
    public String title;
    public String code;
    public Date submissionDeadline;
    public Observatory observatory;
    public Boolean isImmediate;

    public ProposalCycleSynopsis(String title, String code, Date submissionDeadline, Observatory observatory, Boolean isImmediate)
    {
        this.title = title;
        this.code = code;
        this.submissionDeadline = submissionDeadline;
        this.observatory = observatory;
        this.isImmediate = isImmediate;
    }

    public ProposalCycleSynopsis() {}
}
