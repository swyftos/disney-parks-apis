package fw;

import au.j;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum a implements au.a {
    WHEELCHAIR_MAY_REMAIN(j0.icon_may_remain_in_wheelchair, j0.may_remain_wheelchair),
    DESIGNATED_AREA_DISABILITIES(j0.icon_disabilities_designated_viewing, j0.designated_area_disabilities),
    ASSISTIVE_LISTENING(j0.icon_hearing_impairment, j0.assistive_listening),
    VIDEO_CAPTIONING(j0.icon_closed_captioning, j0.video_captioning),
    SIGN_LANGUAGE(j0.icon_sign_language, j0.sign_language),
    WHEELCHAIR_TRANSFER_FROM(j0.icon_transfer_from_wheelchair, j0.transfer_from_wheelchair),
    AMBULATORY(j0.icon_ambulatory, j0.ambulatory);

    private String displayString;
    private final int iconResourceId;
    private final int valueResourceId;

    a(int i, int i2) {
        this.iconResourceId = i;
        this.valueResourceId = i2;
    }

    @Override // au.a
    public String getDisplayString() {
        return this.displayString;
    }

    @Override // au.j
    /* JADX INFO: renamed from: getFacetCategoryType */
    public j.a getCategoryType() {
        return j.a.UNTYPED;
    }

    @Override // au.a
    public int getIconResourceId() {
        return this.iconResourceId;
    }

    @Override // au.j
    public int getValueResourceId() {
        return this.valueResourceId;
    }

    @Override // au.a
    public void setDisplayString(String str) {
        this.displayString = str;
    }
}
