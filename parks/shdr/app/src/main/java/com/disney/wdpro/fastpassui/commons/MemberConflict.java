package com.disney.wdpro.fastpassui.commons;

import com.disney.wdpro.fastpassui.R;
import com.disney.wdpro.fastpassui.model.ConflictType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOT_GXP_ELIGIBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MemberConflict {
    private static final /* synthetic */ MemberConflict[] $VALUES;
    public static final MemberConflict BEFORE_SELECTION_TIME;
    public static final MemberConflict DAILY_LIMIT_REACHED;
    public static final MemberConflict ENTITLEMENT_OVERLAP;
    public static final MemberConflict EXISTING_EXPERIENCE;
    public static final MemberConflict EXISTING_EXPERIENCE_WITHOUT_ENTITLEMENTS;
    public static final MemberConflict FP_LIMIT_REACHED;
    public static final MemberConflict FP_TIER_MAX_REACHED;
    public static final MemberConflict FP_TIER_MAX_REACHED_WITHOUT_ENTITLEMENTS;
    public static final MemberConflict INVALID_PARK_ADMISSION;
    public static final MemberConflict NONE;
    public static final MemberConflict NOT_ENTERED_PARK;
    public static final MemberConflict NOT_GXP_ELIGIBLE;
    public static final MemberConflict NO_PARK_ADMISSION;
    public static final MemberConflict OTHER_FP_AT_THIS_TIME;
    public static final MemberConflict OTHER_FP_AT_THIS_TIME_WITHOUT_ENTITLEMENTS;
    public static final MemberConflict PARK_HOPPER;
    public static final MemberConflict PARK_HOPPER_WITHOUT_ENTITLEMENTS;
    public static final MemberConflict WRONG_PARK_ENTRY;
    private static final Map<ConflictType, MemberConflict> map;
    private int conflictNumber;
    private final List<MemberConflictResolution> conflictResolutions;
    private final ConflictType conflictType;
    private final int descriptionResourceId;
    private final MemberConflict relatedMemberConflict;
    private final int titleResourceId;

    private static /* synthetic */ MemberConflict[] $values() {
        return new MemberConflict[]{NOT_GXP_ELIGIBLE, INVALID_PARK_ADMISSION, FP_LIMIT_REACHED, PARK_HOPPER, PARK_HOPPER_WITHOUT_ENTITLEMENTS, DAILY_LIMIT_REACHED, EXISTING_EXPERIENCE, EXISTING_EXPERIENCE_WITHOUT_ENTITLEMENTS, FP_TIER_MAX_REACHED, FP_TIER_MAX_REACHED_WITHOUT_ENTITLEMENTS, OTHER_FP_AT_THIS_TIME, OTHER_FP_AT_THIS_TIME_WITHOUT_ENTITLEMENTS, ENTITLEMENT_OVERLAP, NOT_ENTERED_PARK, BEFORE_SELECTION_TIME, NO_PARK_ADMISSION, WRONG_PARK_ENTRY, NONE};
    }

    static {
        ConflictType conflictType = ConflictType.NOT_ELIGIBLE;
        int i = R.string.fp_conflicts_not_gxp_eligible_title;
        int i2 = R.string.fp_conflicts_not_gxp_eligible_description;
        MemberConflictResolution memberConflictResolution = MemberConflictResolution.BUY_TICKET;
        MemberConflictResolution memberConflictResolution2 = MemberConflictResolution.LINK_TICKET;
        MemberConflictResolution memberConflictResolution3 = MemberConflictResolution.REMOVE_MEMBER;
        NOT_GXP_ELIGIBLE = new MemberConflict("NOT_GXP_ELIGIBLE", 0, conflictType, null, i, i2, ImmutableList.of(memberConflictResolution, memberConflictResolution2, memberConflictResolution3).asList());
        INVALID_PARK_ADMISSION = new MemberConflict("INVALID_PARK_ADMISSION", 1, ConflictType.INVALID_PARK_ADMISSION, null, R.string.fp_conflicts_invalid_park_admission_title, R.string.fp_conflicts_invalid_park_admission_description, ImmutableList.of(memberConflictResolution3).asList());
        FP_LIMIT_REACHED = new MemberConflict("FP_LIMIT_REACHED", 2, ConflictType.FP_LIMIT_REACHED, null, R.string.fp_conflicts_limit_dpa_entry_title, R.string.fp_conflicts_limit_dpa_entry_description, ImmutableList.of(memberConflictResolution3).asList());
        ConflictType conflictType2 = ConflictType.NONE;
        int i3 = R.string.fp_conflicts_park_hooper_fp_title;
        int i4 = R.string.fp_conflicts_park_hooper_fp_description;
        MemberConflictResolution memberConflictResolution4 = MemberConflictResolution.KEEP_IN_PARTY;
        MemberConflict memberConflict = new MemberConflict("PARK_HOPPER", 3, conflictType2, null, i3, i4, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        PARK_HOPPER = memberConflict;
        PARK_HOPPER_WITHOUT_ENTITLEMENTS = new MemberConflict("PARK_HOPPER_WITHOUT_ENTITLEMENTS", 4, ConflictType.PARK_HOPPER, memberConflict, R.string.fp_conflicts_park_hooper_fp_title, R.string.fp_conflicts_park_hooper_without_entitlements_fp_description, ImmutableList.of(memberConflictResolution3).asList());
        DAILY_LIMIT_REACHED = new MemberConflict("DAILY_LIMIT_REACHED", 5, ConflictType.DAILY_LIMIT_REACHED, null, R.string.fp_conflicts_maximum_fp_reached_title, R.string.fp_conflicts_maximum_fp_reached_description, ImmutableList.of(memberConflictResolution3).asList());
        MemberConflict memberConflict2 = new MemberConflict("EXISTING_EXPERIENCE", 6, conflictType2, null, R.string.fp_conflicts_already_choose_title, R.string.fp_conflicts_already_choose_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        EXISTING_EXPERIENCE = memberConflict2;
        EXISTING_EXPERIENCE_WITHOUT_ENTITLEMENTS = new MemberConflict("EXISTING_EXPERIENCE_WITHOUT_ENTITLEMENTS", 7, ConflictType.EXISTING_EXPERIENCE, memberConflict2, R.string.fp_conflicts_already_choose_title, R.string.fp_conflicts_already_choose_without_entitlements_description, ImmutableList.of(memberConflictResolution3).asList());
        MemberConflict memberConflict3 = new MemberConflict("FP_TIER_MAX_REACHED", 8, conflictType2, null, R.string.fp_conflicts_tier_max_reached_title, R.string.fp_conflicts_tier_max_reached_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        FP_TIER_MAX_REACHED = memberConflict3;
        FP_TIER_MAX_REACHED_WITHOUT_ENTITLEMENTS = new MemberConflict("FP_TIER_MAX_REACHED_WITHOUT_ENTITLEMENTS", 9, ConflictType.FP_TIER_MAX_REACHED, memberConflict3, R.string.fp_conflicts_tier_max_reached_title, R.string.fp_conflicts_tier_max_reached_without_entitlements_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        MemberConflict memberConflict4 = new MemberConflict("OTHER_FP_AT_THIS_TIME", 10, conflictType2, null, R.string.fp_conflicts_other_fp_at_this_time_title, R.string.fp_conflicts_other_fp_at_this_time_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        OTHER_FP_AT_THIS_TIME = memberConflict4;
        OTHER_FP_AT_THIS_TIME_WITHOUT_ENTITLEMENTS = new MemberConflict("OTHER_FP_AT_THIS_TIME_WITHOUT_ENTITLEMENTS", 11, ConflictType.ENTITLEMENT_OVERLAP, memberConflict4, R.string.fp_conflicts_other_fp_at_this_time_title, R.string.fp_conflicts_other_fp_at_this_time_without_entitlements_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        ENTITLEMENT_OVERLAP = new MemberConflict("ENTITLEMENT_OVERLAP", 12, conflictType2, null, R.string.fp_conflict_entitlement_overlap_title, R.string.fp_conflict_entitlement_overlap_title_description, ImmutableList.of(memberConflictResolution4, memberConflictResolution3).asList());
        NOT_ENTERED_PARK = new MemberConflict("NOT_ENTERED_PARK", 13, conflictType2, null, R.string.fp_conflicts_not_entered_park_title, R.string.fp_conflicts_not_entered_park_description, ImmutableList.of(memberConflictResolution3).asList());
        BEFORE_SELECTION_TIME = new MemberConflict("BEFORE_SELECTION_TIME", 14, conflictType2, null, R.string.fp_conflicts_before_selection_time_title, R.string.fp_conflicts_before_selection_time_description, ImmutableList.of(memberConflictResolution3).asList());
        NO_PARK_ADMISSION = new MemberConflict("NO_PARK_ADMISSION", 15, conflictType2, null, R.string.fp_conflicts_not_gxp_eligible_title, R.string.fp_conflicts_not_gxp_eligible_description, ImmutableList.of(memberConflictResolution, memberConflictResolution2, memberConflictResolution3).asList());
        WRONG_PARK_ENTRY = new MemberConflict("WRONG_PARK_ENTRY", 16, conflictType2, null, R.string.fp_conflicts_wrong_park_entry_title, R.string.fp_conflicts_wrong_park_entry_description, ImmutableList.of(memberConflictResolution3).asList());
        NONE = new MemberConflict("NONE", 17, conflictType2, null, R.string.fp_conflicts_header_ok, -1, ImmutableList.builder().build());
        $VALUES = $values();
        ImmutableMap.Builder builder = ImmutableMap.builder();
        for (MemberConflict memberConflict5 : values()) {
            ConflictType conflictType3 = memberConflict5.conflictType;
            if (conflictType3 != ConflictType.NONE) {
                builder.put(conflictType3, memberConflict5);
            }
        }
        map = builder.build();
    }

    private MemberConflict(String str, int i, ConflictType conflictType, MemberConflict memberConflict, int i2, int i3, List list) {
        this(str, i, conflictType, memberConflict, i2, i3, list, -1);
    }

    private MemberConflict(String str, int i, ConflictType conflictType, MemberConflict memberConflict, int i2, int i3, List list, int i4) {
        super(str, i);
        this.conflictType = conflictType;
        this.titleResourceId = i2;
        this.descriptionResourceId = i3;
        this.conflictResolutions = list;
        this.relatedMemberConflict = memberConflict;
        this.conflictNumber = i4;
    }

    public static MemberConflict getMemberConflict(ConflictType conflictType) {
        return map.get(conflictType);
    }

    public static MemberConflict valueOf(String str) {
        return (MemberConflict) Enum.valueOf(MemberConflict.class, str);
    }

    public static MemberConflict[] values() {
        return (MemberConflict[]) $VALUES.clone();
    }

    public boolean contains(MemberConflictResolution memberConflictResolution) {
        return this.conflictResolutions.contains(memberConflictResolution);
    }

    public int getConflictNumber() {
        return this.conflictNumber;
    }

    public int getDescriptionResourceId() {
        return this.descriptionResourceId;
    }

    public MemberConflict getRelatedMemberConflict() {
        return this.relatedMemberConflict;
    }

    public int getTitleResourceId() {
        return this.titleResourceId;
    }

    public boolean hasRelatedMemberConflict() {
        return this.relatedMemberConflict != null;
    }

    public void setConflictNumber(int i) {
        this.conflictNumber = i;
    }
}
