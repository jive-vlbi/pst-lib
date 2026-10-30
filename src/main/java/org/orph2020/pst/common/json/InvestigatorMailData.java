package org.orph2020.pst.common.json;

/*
Convenience class to aggregate the data for the emails sent to a person when they are added
to or removed from an observing proposal as an investigator.
 */

import org.ivoa.dm.proposal.prop.InvestigatorKind;
import org.ivoa.dm.proposal.prop.ObservingProposal;
import org.ivoa.dm.proposal.prop.Person;

public class InvestigatorMailData {

    public String proposalTitle;
    public String personName;
    public String role;
    public String actorName;

    public InvestigatorMailData(ObservingProposal proposal, Person person, InvestigatorKind kind, String actorName) {
        this.proposalTitle = proposal.getTitle();
        this.personName = person.getFullName();
        this.role = kind == InvestigatorKind.PI ? "Principal Investigator" : "Co-Investigator";
        this.actorName = actorName;
    }
}
