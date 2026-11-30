package com.disney.wdpro.wayfinding.model;

import com.disney.wdpro.wayfinding.googlemaps.model.k;
import com.disney.wdpro.wayfinding.googlemaps.model.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes30.dex */
public class e implements Serializable {
    private static final String BOLD_TAG_END = "</b>";
    private static final String BOLD_TAG_START = "<b>";
    private static final String DIV_TAG_START = "<div";
    private static final String PARTIALLY_RESTRICTED_ROAD_TAG = "Partially restricted usage road";
    private static final String PERIOD_SPACE = ". ";
    private static final String REGEX_HTML_DECODING_TAG = "\\&.*?;";
    private static final String REGEX_HTML_ELEMENT_END_TAG = "\\</.*?>";
    private static final String REGEX_HTML_ELEMENT_START_TAG = "\\<.*?>";
    private static final String RESTRICTED_USAGE_ROAD_TAG = "Restricted usage road";
    private static final String WDW_TAG = "Walt Disney World";
    private String mArrivalStop;
    private String mDepartureStop;
    private com.disney.wdpro.wayfinding.googlemaps.model.d mDistance;
    private com.disney.wdpro.wayfinding.googlemaps.model.e mDuration;
    private b mEndLocation;
    private String mInstructions;
    private String mInstructionsAdditionalInfo;
    private String mInstructionsDirection;
    private String mInstructionsManeuver;
    private boolean mIsWDWTransportation;
    private String mManeuver;
    private String mPolyline;
    private b mStartLocation;
    private f mTransportType;
    private Set<String> skylinerAlternateIds;

    public e(k kVar) {
        this.mDistance = kVar.a();
        this.mDuration = kVar.b();
        this.mEndLocation = kVar.c();
        this.mStartLocation = kVar.g();
        r(kVar.d());
        this.mPolyline = kVar.f();
        this.mManeuver = kVar.e();
        if (kVar.i() == null) {
            f transportType = f.getTransportType(this.mManeuver);
            f fVar = f.FERRY;
            this.mTransportType = transportType != fVar ? f.WALKING : fVar;
            return;
        }
        if (kVar.i().c() == null || kVar.i().c().b() == null) {
            this.mTransportType = f.DEFAULT;
            return;
        }
        l lVarI = kVar.i();
        this.mTransportType = f.getTransportTypeByDescription(lVarI.c().b().a());
        this.mDepartureStop = lVarI.b().getName();
        this.mArrivalStop = lVarI.a().getName();
        if (kVar.i().c().a() != null && !kVar.i().c().a().isEmpty()) {
            this.mIsWDWTransportation = WDW_TAG.equals(kVar.i().c().a().get(0).getName());
        }
        if (kVar.i().c() == null || kVar.i().c().getName() == null || this.mTransportType != f.SKYLINER) {
            return;
        }
        if (this.skylinerAlternateIds == null) {
            this.skylinerAlternateIds = new HashSet();
        }
        this.skylinerAlternateIds.add(kVar.i().c().getName());
    }

    private String s(String str) {
        int iIndexOf = str.contains(PARTIALLY_RESTRICTED_ROAD_TAG) ? str.indexOf(PARTIALLY_RESTRICTED_ROAD_TAG) : -1;
        if (str.contains(RESTRICTED_USAGE_ROAD_TAG)) {
            iIndexOf = str.indexOf(RESTRICTED_USAGE_ROAD_TAG);
        }
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf);
            int iLastIndexOf = strSubstring.lastIndexOf(DIV_TAG_START);
            int iIndexOf2 = strSubstring2.indexOf(62);
            if (iLastIndexOf != -1 && iIndexOf2 != -1) {
                String strSubstring3 = str.substring(iLastIndexOf, strSubstring.length() + iIndexOf2 + 1);
                if (str.contains(strSubstring3)) {
                    return str.replace(strSubstring3, "");
                }
            }
        }
        return str;
    }

    private ArrayList<String> t(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.mInstructions = "";
        for (int i = 0; i < arrayList.size(); i++) {
            String strTrim = arrayList.get(i).trim();
            int iIndexOf = strTrim.indexOf(DIV_TAG_START);
            while (iIndexOf != -1) {
                if (iIndexOf != 0) {
                    strTrim = strTrim.substring(0, iIndexOf) + PERIOD_SPACE + strTrim.substring(iIndexOf);
                    iIndexOf += 2;
                }
                iIndexOf = strTrim.indexOf(DIV_TAG_START, iIndexOf + 1);
            }
            String strReplaceAll = strTrim.replaceAll(REGEX_HTML_ELEMENT_START_TAG, "").replaceAll(REGEX_HTML_ELEMENT_END_TAG, "");
            if (strReplaceAll.length() == 1) {
                strReplaceAll = "";
            }
            arrayList2.add(q90.a.a(strReplaceAll));
        }
        return arrayList2;
    }

    private ArrayList<String> u(String str) {
        String strSubstring;
        String strSubstring2;
        if (str.contains(BOLD_TAG_START)) {
            int iLastIndexOf = str.lastIndexOf(BOLD_TAG_START);
            int iLastIndexOf2 = str.lastIndexOf(BOLD_TAG_END) + 4;
            String strSubstring3 = str.substring(0, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf, iLastIndexOf2);
            strSubstring2 = str.substring(iLastIndexOf2);
            str = strSubstring3;
        } else {
            strSubstring = "";
            strSubstring2 = "";
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        arrayList.add(strSubstring);
        arrayList.add(strSubstring2);
        return arrayList;
    }

    public String a() {
        return this.mArrivalStop;
    }

    public String b() {
        return this.mDepartureStop;
    }

    public String c() {
        return this.mDistance.a();
    }

    public long d() {
        return this.mDistance.b();
    }

    public b e() {
        return this.mEndLocation;
    }

    public String f() {
        return this.mInstructions;
    }

    public String g() {
        return this.mInstructionsAdditionalInfo;
    }

    public String h() {
        return this.mInstructionsDirection;
    }

    public String i() {
        return this.mInstructionsManeuver;
    }

    public String j() {
        return this.mManeuver;
    }

    public String k() {
        return this.mPolyline;
    }

    public Set<String> l() {
        return this.skylinerAlternateIds;
    }

    public b m() {
        return this.mStartLocation;
    }

    public f n() {
        return this.mTransportType;
    }

    public boolean o() {
        return this.mIsWDWTransportation;
    }

    public boolean p() {
        return this.mTransportType.isTransit();
    }

    public boolean q() {
        return this.mTransportType.isWalking();
    }

    public void r(String str) {
        ArrayList<String> arrayListT = t(u(s(str.replaceAll(REGEX_HTML_DECODING_TAG, ""))));
        this.mInstructionsDirection = arrayListT.get(0);
        this.mInstructionsManeuver = arrayListT.get(1);
        this.mInstructionsAdditionalInfo = arrayListT.get(2);
        this.mInstructions = this.mInstructionsDirection + this.mInstructionsManeuver + this.mInstructionsAdditionalInfo;
    }
}
