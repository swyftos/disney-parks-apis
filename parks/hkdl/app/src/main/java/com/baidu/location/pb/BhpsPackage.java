package com.baidu.location.pb;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class BhpsPackage extends e {
    public static final int AK_FIELD_NUMBER = 15;
    public static final int ANDROID_VERSION_FIELD_NUMBER = 13;
    public static final int APP_NAME_FIELD_NUMBER = 17;
    public static final int CUID_FIELD_NUMBER = 3;
    public static final int EVENT_BRAND_FIELD_NUMBER = 11;
    public static final int FROM_FIELD_NUMBER = 8;
    public static final int GPS_FIRST_FIELD_NUMBER = 4;
    public static final int GPS_POINT_DELAT_FIELD_NUMBER = 7;
    public static final int GPS_POINT_NUM_FIELD_NUMBER = 1;
    public static final int NAVI_START_OR_END_FLAG_FIELD_NUMBER = 10;
    public static final int PHONE_TYPE_FIELD_NUMBER = 16;
    public static final int RTK_SDK_VERSION_FIELD_NUMBER = 12;
    public static final int SERVICE_VERSION_FIELD_NUMBER = 14;
    public static final int SUB_FROM_FIELD_NUMBER = 9;
    public static final int VERSION_FIELD_NUMBER = 2;
    private List<String> ak_;
    private String androidVersion_;
    private List<String> appName_;
    private int cachedSize;
    private int eventBrand_;
    private int from_;
    private List<BhpsPointDelta> gpsPointDelat_;
    private boolean hasAndroidVersion;
    private boolean hasCuid;
    private boolean hasEventBrand;
    private boolean hasFrom;
    private boolean hasGpsFirst;
    private boolean hasGpsPointNum;
    private boolean hasNaviStartOrEndFlag;
    private boolean hasPhoneType;
    private boolean hasRtkSdkVersion;
    private boolean hasServiceVersion;
    private boolean hasSubFrom;
    private boolean hasVersion;
    private int naviStartOrEndFlag_;
    private String phoneType_;
    private String rtkSdkVersion_;
    private String serviceVersion_;
    private String subFrom_;
    private int gpsPointNum_ = 0;
    private String version_ = "";
    private a cuid_ = a.c;
    private BhpsPointFirst gpsFirst_ = null;

    public BhpsPackage() {
        List list = Collections.EMPTY_LIST;
        this.gpsPointDelat_ = list;
        this.from_ = 0;
        this.subFrom_ = "";
        this.naviStartOrEndFlag_ = 0;
        this.eventBrand_ = 0;
        this.rtkSdkVersion_ = "";
        this.androidVersion_ = "";
        this.serviceVersion_ = "";
        this.ak_ = list;
        this.phoneType_ = "";
        this.appName_ = list;
        this.cachedSize = -1;
    }

    public static BhpsPackage parseFrom(b bVar) throws IOException {
        return new BhpsPackage().m10mergeFrom(bVar);
    }

    public BhpsPackage addAk(String str) {
        str.getClass();
        if (this.ak_.isEmpty()) {
            this.ak_ = new ArrayList();
        }
        this.ak_.add(str);
        return this;
    }

    public BhpsPackage addAppName(String str) {
        str.getClass();
        if (this.appName_.isEmpty()) {
            this.appName_ = new ArrayList();
        }
        this.appName_.add(str);
        return this;
    }

    public BhpsPackage addGpsPointDelat(BhpsPointDelta bhpsPointDelta) {
        if (bhpsPointDelta == null) {
            return this;
        }
        if (this.gpsPointDelat_.isEmpty()) {
            this.gpsPointDelat_ = new ArrayList();
        }
        this.gpsPointDelat_.add(bhpsPointDelta);
        return this;
    }

    public final BhpsPackage clear() {
        clearGpsPointNum();
        clearVersion();
        clearCuid();
        clearGpsFirst();
        clearGpsPointDelat();
        clearFrom();
        clearSubFrom();
        clearNaviStartOrEndFlag();
        clearEventBrand();
        clearRtkSdkVersion();
        clearAndroidVersion();
        clearServiceVersion();
        clearAk();
        clearPhoneType();
        clearAppName();
        this.cachedSize = -1;
        return this;
    }

    public BhpsPackage clearAk() {
        this.ak_ = Collections.EMPTY_LIST;
        return this;
    }

    public BhpsPackage clearAndroidVersion() {
        this.hasAndroidVersion = false;
        this.androidVersion_ = "";
        return this;
    }

    public BhpsPackage clearAppName() {
        this.appName_ = Collections.EMPTY_LIST;
        return this;
    }

    public BhpsPackage clearCuid() {
        this.hasCuid = false;
        this.cuid_ = a.c;
        return this;
    }

    public BhpsPackage clearEventBrand() {
        this.hasEventBrand = false;
        this.eventBrand_ = 0;
        return this;
    }

    public BhpsPackage clearFrom() {
        this.hasFrom = false;
        this.from_ = 0;
        return this;
    }

    public BhpsPackage clearGpsFirst() {
        this.hasGpsFirst = false;
        this.gpsFirst_ = null;
        return this;
    }

    public BhpsPackage clearGpsPointDelat() {
        this.gpsPointDelat_ = Collections.EMPTY_LIST;
        return this;
    }

    public BhpsPackage clearGpsPointNum() {
        this.hasGpsPointNum = false;
        this.gpsPointNum_ = 0;
        return this;
    }

    public BhpsPackage clearNaviStartOrEndFlag() {
        this.hasNaviStartOrEndFlag = false;
        this.naviStartOrEndFlag_ = 0;
        return this;
    }

    public BhpsPackage clearPhoneType() {
        this.hasPhoneType = false;
        this.phoneType_ = "";
        return this;
    }

    public BhpsPackage clearRtkSdkVersion() {
        this.hasRtkSdkVersion = false;
        this.rtkSdkVersion_ = "";
        return this;
    }

    public BhpsPackage clearServiceVersion() {
        this.hasServiceVersion = false;
        this.serviceVersion_ = "";
        return this;
    }

    public BhpsPackage clearSubFrom() {
        this.hasSubFrom = false;
        this.subFrom_ = "";
        return this;
    }

    public BhpsPackage clearVersion() {
        this.hasVersion = false;
        this.version_ = "";
        return this;
    }

    public String getAk(int i) {
        return this.ak_.get(i);
    }

    public int getAkCount() {
        return this.ak_.size();
    }

    public List<String> getAkList() {
        return this.ak_;
    }

    public String getAndroidVersion() {
        return this.androidVersion_;
    }

    public String getAppName(int i) {
        return this.appName_.get(i);
    }

    public int getAppNameCount() {
        return this.appName_.size();
    }

    public List<String> getAppNameList() {
        return this.appName_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getCuid() {
        return this.cuid_;
    }

    public int getEventBrand() {
        return this.eventBrand_;
    }

    public int getFrom() {
        return this.from_;
    }

    public BhpsPointFirst getGpsFirst() {
        return this.gpsFirst_;
    }

    public BhpsPointDelta getGpsPointDelat(int i) {
        return this.gpsPointDelat_.get(i);
    }

    public int getGpsPointDelatCount() {
        return this.gpsPointDelat_.size();
    }

    public List<BhpsPointDelta> getGpsPointDelatList() {
        return this.gpsPointDelat_;
    }

    public int getGpsPointNum() {
        return this.gpsPointNum_;
    }

    public int getNaviStartOrEndFlag() {
        return this.naviStartOrEndFlag_;
    }

    public String getPhoneType() {
        return this.phoneType_;
    }

    public String getRtkSdkVersion() {
        return this.rtkSdkVersion_;
    }

    public int getSerializedSize() {
        int iS = 0;
        int iU = hasGpsPointNum() ? c.u(1, getGpsPointNum()) : 0;
        if (hasVersion()) {
            iU += c.r(2, getVersion());
        }
        if (hasCuid()) {
            iU += c.d(3, getCuid());
        }
        if (hasGpsFirst()) {
            iU += c.l(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            iU += c.l(7, it.next());
        }
        if (hasFrom()) {
            iU += c.u(8, getFrom());
        }
        if (hasSubFrom()) {
            iU += c.r(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            iU += c.u(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            iU += c.u(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            iU += c.r(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            iU += c.r(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            iU += c.r(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        int iS2 = 0;
        while (it2.hasNext()) {
            iS2 += c.s(it2.next());
        }
        int size = iU + iS2 + getAkList().size();
        if (hasPhoneType()) {
            size += c.r(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            iS += c.s(it3.next());
        }
        int size2 = size + iS + (getAppNameList().size() * 2);
        this.cachedSize = size2;
        return size2;
    }

    public String getServiceVersion() {
        return this.serviceVersion_;
    }

    public String getSubFrom() {
        return this.subFrom_;
    }

    public String getVersion() {
        return this.version_;
    }

    public boolean hasAndroidVersion() {
        return this.hasAndroidVersion;
    }

    public boolean hasCuid() {
        return this.hasCuid;
    }

    public boolean hasEventBrand() {
        return this.hasEventBrand;
    }

    public boolean hasFrom() {
        return this.hasFrom;
    }

    public boolean hasGpsFirst() {
        return this.hasGpsFirst;
    }

    public boolean hasGpsPointNum() {
        return this.hasGpsPointNum;
    }

    public boolean hasNaviStartOrEndFlag() {
        return this.hasNaviStartOrEndFlag;
    }

    public boolean hasPhoneType() {
        return this.hasPhoneType;
    }

    public boolean hasRtkSdkVersion() {
        return this.hasRtkSdkVersion;
    }

    public boolean hasServiceVersion() {
        return this.hasServiceVersion;
    }

    public boolean hasSubFrom() {
        return this.hasSubFrom;
    }

    public boolean hasVersion() {
        return this.hasVersion;
    }

    public final boolean isInitialized() {
        if (!this.hasGpsPointNum || !this.hasVersion || !this.hasCuid || !this.hasGpsFirst || !this.hasFrom || !this.hasSubFrom || !getGpsFirst().isInitialized()) {
            return false;
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public BhpsPackage m10mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            switch (iU) {
                case 0:
                    break;
                case 8:
                    setGpsPointNum(bVar.v());
                    break;
                case 18:
                    setVersion(bVar.t());
                    break;
                case 26:
                    setCuid(bVar.h());
                    break;
                case 34:
                    BhpsPointFirst bhpsPointFirst = new BhpsPointFirst();
                    bVar.l(bhpsPointFirst);
                    setGpsFirst(bhpsPointFirst);
                    break;
                case 58:
                    BhpsPointDelta bhpsPointDelta = new BhpsPointDelta();
                    bVar.l(bhpsPointDelta);
                    addGpsPointDelat(bhpsPointDelta);
                    break;
                case BmTrackAnimation.TRACK_BACKWARD /* 64 */:
                    setFrom(bVar.v());
                    break;
                case 74:
                    setSubFrom(bVar.t());
                    break;
                case 80:
                    setNaviStartOrEndFlag(bVar.v());
                    break;
                case 88:
                    setEventBrand(bVar.v());
                    break;
                case 98:
                    setRtkSdkVersion(bVar.t());
                    break;
                case 106:
                    setAndroidVersion(bVar.t());
                    break;
                case 114:
                    setServiceVersion(bVar.t());
                    break;
                case 122:
                    addAk(bVar.t());
                    break;
                case 130:
                    setPhoneType(bVar.t());
                    break;
                case 138:
                    addAppName(bVar.t());
                    break;
                default:
                    if (!parseUnknownField(bVar, iU)) {
                    }
                    break;
            }
        }
        return this;
    }

    public BhpsPackage setAk(int i, String str) {
        str.getClass();
        this.ak_.set(i, str);
        return this;
    }

    public BhpsPackage setAndroidVersion(String str) {
        this.hasAndroidVersion = true;
        this.androidVersion_ = str;
        return this;
    }

    public BhpsPackage setAppName(int i, String str) {
        str.getClass();
        this.appName_.set(i, str);
        return this;
    }

    public BhpsPackage setCuid(a aVar) {
        this.hasCuid = true;
        this.cuid_ = aVar;
        return this;
    }

    public BhpsPackage setEventBrand(int i) {
        this.hasEventBrand = true;
        this.eventBrand_ = i;
        return this;
    }

    public BhpsPackage setFrom(int i) {
        this.hasFrom = true;
        this.from_ = i;
        return this;
    }

    public BhpsPackage setGpsFirst(BhpsPointFirst bhpsPointFirst) {
        if (bhpsPointFirst == null) {
            return clearGpsFirst();
        }
        this.hasGpsFirst = true;
        this.gpsFirst_ = bhpsPointFirst;
        return this;
    }

    public BhpsPackage setGpsPointDelat(int i, BhpsPointDelta bhpsPointDelta) {
        if (bhpsPointDelta == null) {
            return this;
        }
        this.gpsPointDelat_.set(i, bhpsPointDelta);
        return this;
    }

    public BhpsPackage setGpsPointNum(int i) {
        this.hasGpsPointNum = true;
        this.gpsPointNum_ = i;
        return this;
    }

    public BhpsPackage setNaviStartOrEndFlag(int i) {
        this.hasNaviStartOrEndFlag = true;
        this.naviStartOrEndFlag_ = i;
        return this;
    }

    public BhpsPackage setPhoneType(String str) {
        this.hasPhoneType = true;
        this.phoneType_ = str;
        return this;
    }

    public BhpsPackage setRtkSdkVersion(String str) {
        this.hasRtkSdkVersion = true;
        this.rtkSdkVersion_ = str;
        return this;
    }

    public BhpsPackage setServiceVersion(String str) {
        this.hasServiceVersion = true;
        this.serviceVersion_ = str;
        return this;
    }

    public BhpsPackage setSubFrom(String str) {
        this.hasSubFrom = true;
        this.subFrom_ = str;
        return this;
    }

    public BhpsPackage setVersion(String str) {
        this.hasVersion = true;
        this.version_ = str;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasGpsPointNum()) {
            cVar.a0(1, getGpsPointNum());
        }
        if (hasVersion()) {
            cVar.X(2, getVersion());
        }
        if (hasCuid()) {
            cVar.E(3, getCuid());
        }
        if (hasGpsFirst()) {
            cVar.M(4, getGpsFirst());
        }
        Iterator<BhpsPointDelta> it = getGpsPointDelatList().iterator();
        while (it.hasNext()) {
            cVar.M(7, it.next());
        }
        if (hasFrom()) {
            cVar.a0(8, getFrom());
        }
        if (hasSubFrom()) {
            cVar.X(9, getSubFrom());
        }
        if (hasNaviStartOrEndFlag()) {
            cVar.a0(10, getNaviStartOrEndFlag());
        }
        if (hasEventBrand()) {
            cVar.a0(11, getEventBrand());
        }
        if (hasRtkSdkVersion()) {
            cVar.X(12, getRtkSdkVersion());
        }
        if (hasAndroidVersion()) {
            cVar.X(13, getAndroidVersion());
        }
        if (hasServiceVersion()) {
            cVar.X(14, getServiceVersion());
        }
        Iterator<String> it2 = getAkList().iterator();
        while (it2.hasNext()) {
            cVar.X(15, it2.next());
        }
        if (hasPhoneType()) {
            cVar.X(16, getPhoneType());
        }
        Iterator<String> it3 = getAppNameList().iterator();
        while (it3.hasNext()) {
            cVar.X(17, it3.next());
        }
    }

    public static BhpsPackage parseFrom(byte[] bArr) throws d {
        return (BhpsPackage) new BhpsPackage().mergeFrom(bArr);
    }
}
