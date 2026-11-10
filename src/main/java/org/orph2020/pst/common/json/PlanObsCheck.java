package org.orph2020.pst.common.json;

import java.util.List;
import java.util.Map;

/**
 * Result of checking each observation's stored PlanObs (EVN Observation Planner)
 * configuration against its technical goal. The PlanObs values are computed by the
 * 'planobs_check.py' script running vlbiplanobs; the comparison is informational only.
 */
public class PlanObsCheck {
    public long proposalCode;
    /** proposal-level warnings (e.g. stations requiring an external proposal) */
    public List<String> warnings;
    public List<ObservationCheck> observations;

    public PlanObsCheck(long proposalCode, List<ObservationCheck> observations) {
        this.proposalCode = proposalCode;
        this.observations = observations;
    }

    public PlanObsCheck() {
    }

    /**
     * Result for a single Observation.
     */
    public static class ObservationCheck {
        public long observationId;
        public String targetName;
        public Long technicalGoalId;
        /** true when a PlanObs configuration existed and could be evaluated */
        public boolean checked;
        public List<String> info;
        public List<String> warnings;
        public List<String> errors;
        /** the values computed by PlanObs for this observation's configuration */
        public Map<String, Object> values;

        public ObservationCheck() {
        }
    }
}
