package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.location.e.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new a();
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_LANE_HD_LOCATION = 603;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckFlowError = 506;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;
    private String A;
    private String B;
    private String C;
    private double D;
    private boolean E;
    private int F;
    private int G;
    private String H;
    private int I;
    private String J;
    private int K;
    private int L;
    private int M;
    private int N;
    private String O;
    private String P;
    private String Q;
    private int R;
    private List<Poi> S;
    private String T;
    private String U;
    private String V;
    private Bundle W;
    private int X;
    private int Y;
    private long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10981a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f10982a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10983b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private String f10984b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f10985c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private double f10986c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f10987d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private double f10988d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10989e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f10990e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f10991f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private PoiRegion f10992f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10993g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f10994g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10995h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private double f10996h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10997i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f10998i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10999j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f11000j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f11001k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private BDLocation f11002k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f11003l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Bundle f11004l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11005m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f11006m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f11007n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f11008n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f11011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f11012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f11014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f11015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f11016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f11017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f11018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Address f11020z;

    class a implements Parcelable.Creator<BDLocation> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation createFromParcel(Parcel parcel) {
            return new BDLocation(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation[] newArray(int i6) {
            return new BDLocation[i6];
        }
    }

    public BDLocation() {
        this.f10981a = 0;
        this.f10983b = null;
        this.f10985c = Double.MIN_VALUE;
        this.f10987d = Double.MIN_VALUE;
        this.f10989e = false;
        this.f10991f = Double.MIN_VALUE;
        this.f10993g = false;
        this.f10995h = 0.0f;
        this.f10997i = false;
        this.f10999j = 0.0f;
        this.f11003l = 0.0f;
        this.f11005m = -1;
        this.f11007n = 0.0f;
        this.f11009o = false;
        this.f11010p = -1;
        this.f11011q = -1.0f;
        this.f11012r = null;
        this.f11013s = false;
        this.f11014t = null;
        this.f11015u = null;
        this.f11016v = null;
        this.f11017w = null;
        this.f11018x = null;
        this.f11019y = false;
        this.f11020z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.f10982a0 = null;
        this.f10984b0 = null;
        this.f10986c0 = Double.MIN_VALUE;
        this.f10988d0 = Double.MIN_VALUE;
        this.f10990e0 = false;
        this.f10992f0 = null;
        this.f10994g0 = -1.0f;
        this.f10996h0 = -1.0d;
        this.f10998i0 = 0;
        this.f11000j0 = -1;
        this.f11004l0 = null;
        this.f11006m0 = null;
        this.f11008n0 = -1L;
    }

    private void a(Boolean bool) {
        this.f11019y = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAcc() {
        return this.D;
    }

    public String getAdCode() {
        return this.f11020z.adcode;
    }

    public String getAddrStr() {
        return this.f11020z.address;
    }

    public Address getAddress() {
        return this.f11020z;
    }

    public double getAltitude() {
        return this.f10991f;
    }

    public String getBuildingID() {
        return this.B;
    }

    public String getBuildingName() {
        return this.C;
    }

    public String getCity() {
        return this.f11020z.city;
    }

    public String getCityCode() {
        return this.f11020z.cityCode;
    }

    public String getCoorType() {
        return this.f11012r;
    }

    public String getCountry() {
        return this.f11020z.country;
    }

    public String getCountryCode() {
        return this.f11020z.countryCode;
    }

    public long getDelayTime() {
        return this.Z;
    }

    @Deprecated
    public float getDerect() {
        return this.f11011q;
    }

    public float getDirection() {
        return this.f11011q;
    }

    public double getDisToRealLocation() {
        return this.f10996h0;
    }

    public String getDistrict() {
        return this.f11020z.district;
    }

    public Bundle getExtraInfo() {
        return this.f11004l0;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.W;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.A;
    }

    public double[] getFusionLocInfo(String str) {
        return this.W.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.X;
    }

    public float getGnssBiasProb() {
        return this.f10994g0;
    }

    public int getGnssCheckStatus() {
        return this.Y;
    }

    public String getGnssProvider() {
        return this.f11006m0;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.X;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.f10994g0;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.Y;
    }

    public int getInOutStatus() {
        return this.R;
    }

    public int getIndoorLocationSource() {
        return this.N;
    }

    public int getIndoorLocationSurpport() {
        return this.L;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.P;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.O;
    }

    public int getIndoorNetworkState() {
        return this.M;
    }

    public String getIndoorSurpportPolygon() {
        return this.Q;
    }

    public double getLatitude() {
        return this.f10985c;
    }

    public int getLocType() {
        return this.f10981a;
    }

    public String getLocTypeDescription() {
        return this.T;
    }

    public String getLocationDescribe() {
        return this.f11016v;
    }

    public String getLocationID() {
        return this.U;
    }

    public int getLocationWhere() {
        return this.G;
    }

    public double getLongitude() {
        return this.f10987d;
    }

    public int getMockGnssProbability() {
        return this.f11000j0;
    }

    public int getMockGnssStrategy() {
        return this.f10998i0;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.f11000j0;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.f10998i0;
    }

    public String getNetworkLocationType() {
        return this.H;
    }

    public double getNrlLat() {
        return this.f10986c0;
    }

    public double getNrlLon() {
        return this.f10988d0;
    }

    public String getNrlResult() {
        return this.f10982a0;
    }

    @Deprecated
    public int getOperators() {
        return this.I;
    }

    public List<Poi> getPoiList() {
        return this.S;
    }

    public PoiRegion getPoiRegion() {
        return this.f10992f0;
    }

    public String getProvince() {
        return this.f11020z.province;
    }

    public float getRadius() {
        return this.f10999j;
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.f11002k0;
        }
        return null;
    }

    public String getRetFields(String str) {
        return this.W.getString(str);
    }

    public String getRoadLocString() {
        return this.V;
    }

    public int getSatelliteNumber() {
        this.f11009o = true;
        return this.f11010p;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.f11016v;
    }

    public String getSemanticParams() {
        return this.f11015u;
    }

    public float getSpeed() {
        return this.f10995h;
    }

    public String getStreet() {
        return this.f11020z.street;
    }

    public String getStreetNumber() {
        return this.f11020z.streetNumber;
    }

    public String getTime() {
        return this.f10983b;
    }

    public long getTimeStamp() {
        return this.f11008n0;
    }

    public String getTown() {
        return this.f11020z.town;
    }

    public String getTownCode() {
        return this.f11020z.townCode;
    }

    public String getTraffic() {
        return this.f11001k;
    }

    public float getTrafficConfidence() {
        return this.f11003l;
    }

    public float getTrafficSkipProb() {
        return this.f11007n;
    }

    public int getUserIndoorState() {
        return this.K;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.W;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.W.getString("vdr");
    }

    public String getViaductResult() {
        return this.f10984b0;
    }

    public boolean hasAddr() {
        return this.f11013s;
    }

    public boolean hasAltitude() {
        return this.f10989e;
    }

    public boolean hasRadius() {
        return this.f10997i;
    }

    public boolean hasSateNumber() {
        return this.f11009o;
    }

    public boolean hasSpeed() {
        return this.f10993g;
    }

    public boolean isCellChangeFlag() {
        return this.f11019y;
    }

    public boolean isInIndoorPark() {
        return this.f10990e0;
    }

    public boolean isIndoorLocMode() {
        return this.E;
    }

    public boolean isNrlAvailable() {
        return (this.f10988d0 == Double.MIN_VALUE || this.f10986c0 == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.F;
    }

    public int isTrafficStation() {
        return this.f11005m;
    }

    public void setAcc(double d7) {
        this.D = d7;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.f11020z = address;
            this.f11013s = true;
        }
    }

    public void setAddrStr(String str) {
        this.f11014t = str;
        this.f11013s = str != null;
    }

    public void setAltitude(double d7) {
        if (d7 < 9999.0d) {
            this.f10991f = d7;
            this.f10989e = true;
        }
    }

    public void setBuildingID(String str) {
        this.B = str;
    }

    public void setBuildingName(String str) {
        this.C = str;
    }

    public void setCoorType(String str) {
        this.f11012r = str;
    }

    public void setDelayTime(long j6) {
        this.Z = j6;
    }

    public void setDirection(float f6) {
        this.f11011q = f6;
    }

    public void setDisToRealLocation(double d7) {
        this.f10996h0 = d7;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.f11004l0 = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.A = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i6) {
        this.X = i6;
    }

    public void setGnssBiasProb(float f6) {
        this.f10994g0 = f6;
    }

    public void setGnssCheckStatus(int i6) {
        this.Y = i6;
    }

    public void setGnssProvider(String str) {
        this.f11006m0 = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i6) {
        this.X = i6;
    }

    @Deprecated
    public void setGpsBiasProb(float f6) {
        this.f10994g0 = f6;
    }

    @Deprecated
    public void setGpsCheckStatus(int i6) {
        this.Y = i6;
    }

    public void setInOutStatus(int i6) {
        this.R = i6;
    }

    public void setIndoorLocMode(boolean z6) {
        this.E = z6;
    }

    public void setIndoorLocationSource(int i6) {
        this.N = i6;
    }

    public void setIndoorLocationSurpport(int i6) {
        this.L = i6;
    }

    public void setIndoorNetworkState(int i6) {
        this.M = i6;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.Q = str;
    }

    public void setIsInIndoorPark(boolean z6) {
        this.f10990e0 = z6;
    }

    public void setIsTrafficStation(int i6) {
        this.f11005m = i6;
    }

    public void setLatitude(double d7) {
        this.f10985c = d7;
    }

    public void setLocType(int i6) {
        this.f10981a = i6;
        if (i6 == 66) {
            setLocTypeDescription("Offline location successful!");
            return;
        }
        if (i6 != 67) {
            if (i6 == 167) {
                setLocTypeDescription("NetWork location failed because baidu location service can not caculate the location!");
                return;
            }
            if (i6 == 505) {
                setLocTypeDescription("NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !");
                return;
            }
            switch (i6) {
                case 61:
                    setLocTypeDescription("GPS location successful!");
                    setUserIndoorState(0);
                    setGnssProvider(BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM);
                    break;
                case TypeCriteriaException /* 62 */:
                    setLocTypeDescription("Location failed beacuse we can not get any loc information!");
                    break;
                case TypeNetWorkException /* 63 */:
                    break;
                default:
                    switch (i6) {
                        case TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL /* 69 */:
                            setLocTypeDescription("Location failed because the location service switch is not on");
                            break;
                        case TYPE_NO_PERMISSION_LOCATION_FAIL /* 70 */:
                            setLocTypeDescription("Location failed because the location permission is not enabled");
                            break;
                        case TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                            setLocTypeDescription("Location failed because the location service switch is not on and the location permission is not enabled");
                            break;
                        default:
                            switch (i6) {
                                case TypeCoarseLocation /* 160 */:
                                    setLocTypeDescription("Coarse location successful");
                                    break;
                                case TypeNetWorkLocation /* 161 */:
                                    setLocTypeDescription("NetWork location successful!");
                                    break;
                                case TypeServerDecryptError /* 162 */:
                                    setLocTypeDescription("NetWork location failed because baidu location service can not decrypt the request query, please check the so file !");
                                    break;
                                default:
                                    setLocTypeDescription("UnKnown!");
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        setLocTypeDescription("Offline location failed, please check the net (wifi/cell)!");
    }

    public void setLocTypeDescription(String str) {
        this.T = str;
    }

    public void setLocationDescribe(String str) {
        this.f11016v = str;
    }

    public void setLocationID(String str) {
        this.U = str;
    }

    public void setLocationWhere(int i6) {
        this.G = i6;
    }

    public void setLongitude(double d7) {
        this.f10987d = d7;
    }

    public void setMockGnssProbability(int i6) {
        this.f11000j0 = i6;
    }

    public void setMockGnssStrategy(int i6) {
        this.f10998i0 = i6;
    }

    @Deprecated
    public void setMockGpsProbability(int i6) {
        this.f11000j0 = i6;
    }

    @Deprecated
    public void setMockGpsStrategy(int i6) {
        this.f10998i0 = i6;
    }

    public void setNetworkLocationType(String str) {
        this.H = str;
    }

    public void setNrlData(String str) {
        this.f10982a0 = str;
    }

    public void setOperators(int i6) {
        this.I = i6;
    }

    public void setParkAvailable(int i6) {
        this.F = i6;
    }

    public void setPoiList(List<Poi> list) {
        this.S = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.f10992f0 = poiRegion;
    }

    public void setRadius(float f6) {
        this.f10999j = f6;
        this.f10997i = true;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.f11002k0 = bDLocation;
        }
    }

    public void setRetFields(String str, String str2) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putString(str, str2);
    }

    public void setRoadLocString(float f6, float f7, String str, String str2) {
        String str3;
        String str4 = ((double) f6) > 0.001d ? String.format("%.2f", Float.valueOf(f6)) : "";
        String str5 = ((double) f7) > 0.001d ? String.format("%.2f", Float.valueOf(f7)) : "";
        String str6 = this.f10982a0;
        if (str6 != null) {
            Locale locale = Locale.US;
            str3 = String.format(locale, "%s|%s,%s", str6, str4, str5);
            String str7 = this.f10984b0;
            if (str7 != null) {
                str3 = String.format(locale, "%s|%s", str3, str7);
            }
        } else {
            str3 = null;
        }
        if (str == null) {
            str = str3;
        } else if (str3 != null) {
            str = String.format(Locale.US, "%s|%s", str3, str);
        }
        if (str2 == null) {
            str2 = str;
        } else if (str != null) {
            str2 = String.format(Locale.US, "%s|%s", str, str2);
        }
        this.V = str2;
    }

    public void setSatelliteNumber(int i6) {
        this.f11010p = i6;
    }

    public void setSemanticParams(String str) {
        this.f11015u = str;
    }

    public void setSpeed(float f6) {
        this.f10995h = f6;
        this.f10993g = true;
    }

    public void setTime(String str) {
        this.f10983b = str;
        setLocationID(i.a(str));
    }

    public void setTimeStamp(long j6) {
        this.f11008n0 = j6;
    }

    public void setTraffic(String str) {
        this.f11001k = str;
    }

    public void setTrafficConfidence(float f6) {
        this.f11003l = f6;
    }

    public void setTrafficSkipProb(float f6) {
        this.f11007n = f6;
    }

    public void setUserIndoorState(int i6) {
        this.K = i6;
    }

    public void setVdrJsonValue(String str) {
        try {
            if (this.W == null) {
                this.W = new Bundle();
            }
            this.W.putString("vdr", str);
        } catch (Exception unused) {
        }
    }

    public void setViaductData(String str) {
        this.f10984b0 = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&altitude=" + getAltitude() + "&speed=" + getSpeed() + "&time=" + getTimeStamp() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f10981a);
        parcel.writeString(this.f10983b);
        parcel.writeLong(this.f11008n0);
        parcel.writeDouble(this.f10985c);
        parcel.writeDouble(this.f10987d);
        parcel.writeDouble(this.f10991f);
        parcel.writeFloat(this.f10995h);
        parcel.writeFloat(this.f10999j);
        parcel.writeString(this.f11001k);
        parcel.writeFloat(this.f11003l);
        parcel.writeInt(this.f11005m);
        parcel.writeFloat(this.f11007n);
        parcel.writeInt(this.f11010p);
        parcel.writeFloat(this.f11011q);
        parcel.writeString(this.A);
        parcel.writeInt(this.F);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeDouble(this.D);
        parcel.writeString(this.H);
        parcel.writeString(this.f11020z.province);
        parcel.writeString(this.f11020z.city);
        parcel.writeString(this.f11020z.district);
        parcel.writeString(this.f11020z.street);
        parcel.writeString(this.f11020z.streetNumber);
        parcel.writeString(this.f11020z.cityCode);
        parcel.writeString(this.f11020z.address);
        parcel.writeString(this.f11020z.country);
        parcel.writeString(this.f11020z.countryCode);
        parcel.writeString(this.f11020z.adcode);
        parcel.writeString(this.f11020z.town);
        parcel.writeString(this.f11020z.townCode);
        parcel.writeInt(this.I);
        parcel.writeString(this.J);
        parcel.writeString(this.f11016v);
        parcel.writeString(this.f11017w);
        parcel.writeString(this.f11018x);
        parcel.writeInt(this.G);
        parcel.writeString(this.T);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeString(this.O);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.X);
        parcel.writeString(this.U);
        parcel.writeInt(this.Y);
        parcel.writeString(this.V);
        parcel.writeString(this.f10982a0);
        parcel.writeString(this.f10984b0);
        parcel.writeLong(this.Z);
        parcel.writeDouble(this.f10986c0);
        parcel.writeDouble(this.f10988d0);
        parcel.writeFloat(this.f10994g0);
        parcel.writeDouble(this.f10996h0);
        parcel.writeInt(this.f10998i0);
        parcel.writeInt(this.f11000j0);
        parcel.writeString(this.f11012r);
        parcel.writeString(this.f11006m0);
        parcel.writeString(this.f11015u);
        parcel.writeParcelable(this.f11002k0, i6);
        parcel.writeBooleanArray(new boolean[]{this.f10989e, this.f10993g, this.f10997i, this.f11009o, this.f11013s, this.f11019y, this.E, this.f10990e0});
        parcel.writeList(this.S);
        parcel.writeBundle(this.W);
        parcel.writeBundle(this.f11004l0);
        parcel.writeParcelable(this.f10992f0, i6);
    }

    private BDLocation(Parcel parcel) {
        this.f10981a = 0;
        this.f10983b = null;
        this.f10985c = Double.MIN_VALUE;
        this.f10987d = Double.MIN_VALUE;
        this.f10989e = false;
        this.f10991f = Double.MIN_VALUE;
        this.f10993g = false;
        this.f10995h = 0.0f;
        this.f10997i = false;
        this.f10999j = 0.0f;
        this.f11003l = 0.0f;
        this.f11005m = -1;
        this.f11007n = 0.0f;
        this.f11009o = false;
        this.f11010p = -1;
        this.f11011q = -1.0f;
        this.f11012r = null;
        this.f11013s = false;
        this.f11014t = null;
        this.f11015u = null;
        this.f11016v = null;
        this.f11017w = null;
        this.f11018x = null;
        this.f11019y = false;
        this.f11020z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.f10982a0 = null;
        this.f10984b0 = null;
        this.f10986c0 = Double.MIN_VALUE;
        this.f10988d0 = Double.MIN_VALUE;
        this.f10990e0 = false;
        this.f10992f0 = null;
        this.f10994g0 = -1.0f;
        this.f10996h0 = -1.0d;
        this.f10998i0 = 0;
        this.f11000j0 = -1;
        this.f11004l0 = null;
        this.f11006m0 = null;
        this.f11008n0 = -1L;
        this.f10981a = parcel.readInt();
        this.f10983b = parcel.readString();
        this.f11008n0 = parcel.readLong();
        this.f10985c = parcel.readDouble();
        this.f10987d = parcel.readDouble();
        this.f10991f = parcel.readDouble();
        this.f10995h = parcel.readFloat();
        this.f10999j = parcel.readFloat();
        this.f11001k = parcel.readString();
        this.f11003l = parcel.readFloat();
        this.f11005m = parcel.readInt();
        this.f11007n = parcel.readFloat();
        this.f11010p = parcel.readInt();
        this.f11011q = parcel.readFloat();
        this.A = parcel.readString();
        this.F = parcel.readInt();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readDouble();
        this.H = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        this.f11020z = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(string10).townCode(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.I = parcel.readInt();
        this.J = parcel.readString();
        this.f11016v = parcel.readString();
        this.f11017w = parcel.readString();
        this.f11018x = parcel.readString();
        this.G = parcel.readInt();
        this.T = parcel.readString();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.O = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readInt();
        this.X = parcel.readInt();
        this.U = parcel.readString();
        this.Y = parcel.readInt();
        this.V = parcel.readString();
        this.f10982a0 = parcel.readString();
        this.f10984b0 = parcel.readString();
        this.Z = parcel.readLong();
        this.f10986c0 = parcel.readDouble();
        this.f10988d0 = parcel.readDouble();
        this.f10994g0 = parcel.readFloat();
        this.f10996h0 = parcel.readDouble();
        this.f10998i0 = parcel.readInt();
        this.f11000j0 = parcel.readInt();
        this.f11012r = parcel.readString();
        this.f11006m0 = parcel.readString();
        this.f11015u = parcel.readString();
        try {
            this.f11002k0 = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e7) {
            this.f11002k0 = null;
            e7.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.f10989e = zArr[0];
            this.f10993g = zArr[1];
            this.f10997i = zArr[2];
            this.f11009o = zArr[3];
            this.f11013s = zArr[4];
            this.f11019y = zArr[5];
            this.E = zArr[6];
            this.f10990e0 = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.S = null;
        } else {
            this.S = arrayList;
        }
        try {
            this.W = parcel.readBundle();
        } catch (Exception e9) {
            e9.printStackTrace();
            this.W = new Bundle();
        }
        try {
            this.f11004l0 = parcel.readBundle();
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f11004l0 = new Bundle();
        }
        try {
            this.f10992f0 = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e11) {
            this.f10992f0 = null;
            e11.printStackTrace();
        }
    }

    /* synthetic */ BDLocation(Parcel parcel, a aVar) {
        this(parcel);
    }

    public BDLocation(BDLocation bDLocation) {
        this.f10981a = 0;
        ArrayList arrayList = null;
        this.f10983b = null;
        this.f10985c = Double.MIN_VALUE;
        this.f10987d = Double.MIN_VALUE;
        this.f10989e = false;
        this.f10991f = Double.MIN_VALUE;
        this.f10993g = false;
        this.f10995h = 0.0f;
        this.f10997i = false;
        this.f10999j = 0.0f;
        this.f11003l = 0.0f;
        this.f11005m = -1;
        this.f11007n = 0.0f;
        this.f11009o = false;
        this.f11010p = -1;
        this.f11011q = -1.0f;
        this.f11012r = null;
        this.f11013s = false;
        this.f11014t = null;
        this.f11015u = null;
        this.f11016v = null;
        this.f11017w = null;
        this.f11018x = null;
        this.f11019y = false;
        this.f11020z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.f10982a0 = null;
        this.f10984b0 = null;
        this.f10986c0 = Double.MIN_VALUE;
        this.f10988d0 = Double.MIN_VALUE;
        this.f10990e0 = false;
        this.f10992f0 = null;
        this.f10994g0 = -1.0f;
        this.f10996h0 = -1.0d;
        this.f10998i0 = 0;
        this.f11000j0 = -1;
        this.f11004l0 = null;
        this.f11006m0 = null;
        this.f11008n0 = -1L;
        this.f10981a = bDLocation.f10981a;
        this.f10983b = bDLocation.f10983b;
        this.f11008n0 = bDLocation.f11008n0;
        this.f10985c = bDLocation.f10985c;
        this.f10987d = bDLocation.f10987d;
        this.f10989e = bDLocation.f10989e;
        this.f10991f = bDLocation.f10991f;
        this.f10993g = bDLocation.f10993g;
        this.f10995h = bDLocation.f10995h;
        this.f10997i = bDLocation.f10997i;
        this.f10999j = bDLocation.f10999j;
        this.f11001k = bDLocation.f11001k;
        this.f11003l = bDLocation.f11003l;
        this.f11005m = bDLocation.f11005m;
        this.f11007n = bDLocation.f11007n;
        this.f11009o = bDLocation.f11009o;
        this.f11010p = bDLocation.f11010p;
        this.f11011q = bDLocation.f11011q;
        this.f11012r = bDLocation.f11012r;
        this.f11013s = bDLocation.f11013s;
        this.f11014t = bDLocation.f11014t;
        this.f11019y = bDLocation.f11019y;
        this.f11020z = new Address.Builder().country(bDLocation.f11020z.country).countryCode(bDLocation.f11020z.countryCode).province(bDLocation.f11020z.province).city(bDLocation.f11020z.city).cityCode(bDLocation.f11020z.cityCode).district(bDLocation.f11020z.district).street(bDLocation.f11020z.street).streetNumber(bDLocation.f11020z.streetNumber).adcode(bDLocation.f11020z.adcode).town(bDLocation.f11020z.town).townCode(bDLocation.f11020z.townCode).build();
        this.A = bDLocation.A;
        this.B = bDLocation.B;
        this.C = bDLocation.C;
        this.D = bDLocation.D;
        this.G = bDLocation.G;
        this.F = bDLocation.F;
        this.E = bDLocation.E;
        this.H = bDLocation.H;
        this.I = bDLocation.I;
        this.J = bDLocation.J;
        this.f11016v = bDLocation.f11016v;
        this.f11017w = bDLocation.f11017w;
        this.f11018x = bDLocation.f11018x;
        this.K = bDLocation.K;
        this.L = bDLocation.L;
        this.M = bDLocation.L;
        this.N = bDLocation.N;
        this.O = bDLocation.O;
        this.P = bDLocation.P;
        this.Q = bDLocation.Q;
        this.R = bDLocation.R;
        this.X = bDLocation.X;
        this.V = bDLocation.V;
        this.f10982a0 = bDLocation.f10982a0;
        this.f10984b0 = bDLocation.f10984b0;
        this.f10986c0 = bDLocation.f10986c0;
        this.f10988d0 = bDLocation.f10988d0;
        this.Z = bDLocation.Z;
        this.f10996h0 = bDLocation.f10996h0;
        this.f10998i0 = bDLocation.f10998i0;
        this.f11000j0 = bDLocation.f11000j0;
        this.f11002k0 = bDLocation.f11002k0;
        this.U = bDLocation.U;
        if (bDLocation.S != null) {
            arrayList = new ArrayList();
            for (int i6 = 0; i6 < bDLocation.S.size(); i6++) {
                Poi poi = bDLocation.S.get(i6);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.S = arrayList;
        this.T = bDLocation.T;
        this.W = bDLocation.W;
        this.Y = bDLocation.Y;
        this.f10990e0 = bDLocation.f10990e0;
        this.f10992f0 = bDLocation.f10992f0;
        this.f10994g0 = bDLocation.f10994g0;
        this.f11004l0 = bDLocation.f11004l0;
        this.f11006m0 = bDLocation.f11006m0;
        this.f11015u = bDLocation.f11015u;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x04c0 A[Catch: Error -> 0x0148, Exception -> 0x014b, TRY_LEAVE, TryCatch #1 {Exception -> 0x014b, blocks: (B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:34:0x01b4, B:37:0x01c3, B:40:0x01d8, B:43:0x01e9, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:227:0x04aa), top: B:385:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:236:0x0518 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0526 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0536 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0542 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0555 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0563 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x056e A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x057c A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0587 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x0595 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x05a0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05b0 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:269:0x05be A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x05ea A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x05fa A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x0602  */
    /* JADX WARN: Code duplicated, block: B:285:0x0605 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x0610 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0629 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x0639 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0649 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x066a A[Catch: Error -> 0x0148, Exception -> 0x0688, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0674 A[Catch: Error -> 0x0148, Exception -> 0x0688, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0690 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x069c A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x06a0 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:314:0x06a5 A[Catch: Error -> 0x0148, Exception -> 0x05ff, TRY_LEAVE, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x06b5 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:320:0x06bf A[Catch: Error -> 0x0148, Exception -> 0x052a, TRY_LEAVE, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x06c9 A[Catch: Error -> 0x0148, Exception -> 0x06d9, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:324:0x06d5 A[Catch: Error -> 0x0148, Exception -> 0x06d9, TRY_LEAVE, TryCatch #3 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0150, B:20:0x0156, B:21:0x015d, B:23:0x0163, B:24:0x016f, B:25:0x0173, B:27:0x0177, B:28:0x017c, B:32:0x0185, B:34:0x01b4, B:35:0x01bb, B:37:0x01c3, B:38:0x01d0, B:40:0x01d8, B:41:0x01e1, B:43:0x01e9, B:44:0x01f6, B:47:0x0200, B:49:0x020e, B:51:0x021a, B:52:0x021d, B:53:0x021f, B:55:0x0227, B:56:0x023a, B:58:0x0240, B:60:0x025e, B:62:0x0269, B:64:0x026f, B:66:0x0278, B:67:0x0285, B:68:0x0287, B:70:0x028f, B:72:0x029b, B:73:0x029d, B:75:0x02a5, B:77:0x02b3, B:79:0x02be, B:81:0x02c6, B:83:0x02d1, B:85:0x02d9, B:87:0x02e4, B:89:0x02ec, B:91:0x02f7, B:93:0x02ff, B:95:0x030a, B:96:0x0313, B:98:0x031b, B:100:0x0327, B:101:0x0329, B:104:0x0331, B:108:0x033c, B:110:0x0344, B:112:0x034c, B:114:0x0354, B:116:0x035c, B:118:0x0364, B:120:0x036c, B:122:0x0374, B:124:0x037c, B:126:0x0384, B:129:0x038f, B:131:0x0397, B:133:0x03a2, B:135:0x03aa, B:137:0x03b5, B:139:0x03bd, B:141:0x03c8, B:143:0x03d0, B:145:0x03db, B:147:0x03e3, B:149:0x03ee, B:151:0x03f6, B:229:0x04c0, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:276:0x05dc, B:278:0x05ea, B:280:0x05fa, B:285:0x0605, B:286:0x0608, B:288:0x0610, B:289:0x0621, B:291:0x0629, B:292:0x0631, B:294:0x0639, B:295:0x0641, B:297:0x0649, B:298:0x0652, B:300:0x065a, B:302:0x066a, B:304:0x0674, B:306:0x0678, B:308:0x0688, B:310:0x0690, B:312:0x069c, B:313:0x06a0, B:314:0x06a5, B:317:0x06ad, B:319:0x06b5, B:321:0x06c3, B:323:0x06c9, B:324:0x06d5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:153:0x0417, B:155:0x0422, B:167:0x0437, B:173:0x0441, B:181:0x044c, B:189:0x0457, B:197:0x0461, B:205:0x046e, B:213:0x047d, B:221:0x048e, B:227:0x04aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:387:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x06dd A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x06e1 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x06ee A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x06fe A[Catch: Error -> 0x0148, Exception -> 0x052a, TRY_LEAVE, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x070e A[Catch: all -> 0x0733, TryCatch #11 {all -> 0x0733, blocks: (B:337:0x0708, B:339:0x070e, B:341:0x0714, B:343:0x0718, B:345:0x0730), top: B:399:0x0708 }] */
    /* JADX WARN: Code duplicated, block: B:345:0x0730 A[Catch: all -> 0x0733, TRY_LEAVE, TryCatch #11 {all -> 0x0733, blocks: (B:337:0x0708, B:339:0x070e, B:341:0x0714, B:343:0x0718, B:345:0x0730), top: B:399:0x0708 }] */
    /* JADX WARN: Code duplicated, block: B:353:0x074d A[Catch: all -> 0x076a, TryCatch #5 {all -> 0x076a, blocks: (B:351:0x073f, B:353:0x074d, B:355:0x0755), top: B:390:0x073f }] */
    /* JADX WARN: Code duplicated, block: B:355:0x0755 A[Catch: all -> 0x076a, TRY_LEAVE, TryCatch #5 {all -> 0x076a, blocks: (B:351:0x073f, B:353:0x074d, B:355:0x0755), top: B:390:0x073f }] */
    /* JADX WARN: Code duplicated, block: B:361:0x0778 A[Catch: Error -> 0x0148, Exception -> 0x052a, TryCatch #2 {Exception -> 0x052a, blocks: (B:8:0x00b5, B:32:0x0185, B:35:0x01bb, B:38:0x01d0, B:41:0x01e1, B:44:0x01f6, B:101:0x0329, B:234:0x0510, B:236:0x0518, B:238:0x0526, B:241:0x052e, B:243:0x0536, B:245:0x0542, B:246:0x054d, B:248:0x0555, B:250:0x0563, B:251:0x0566, B:253:0x056e, B:255:0x057c, B:256:0x057f, B:258:0x0587, B:260:0x0595, B:261:0x0598, B:263:0x05a0, B:264:0x05a8, B:266:0x05b0, B:272:0x05c7, B:269:0x05be, B:273:0x05ca, B:274:0x05d4, B:317:0x06ad, B:319:0x06b5, B:325:0x06d9, B:327:0x06dd, B:329:0x06e6, B:331:0x06ee, B:332:0x06f6, B:334:0x06fe, B:348:0x0734, B:349:0x0737, B:359:0x0770, B:361:0x0778, B:358:0x076c, B:328:0x06e1, B:320:0x06bf, B:316:0x06aa, B:233:0x050a, B:369:0x0792, B:371:0x0797), top: B:386:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:390:0x073f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x05dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x065a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0685 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    public BDLocation(String str) {
        boolean z6;
        ?? r6;
        boolean z7;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z8;
        String string;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        JSONObject jSONObject2;
        int i6;
        String[] strArrSplit;
        int iOptInt;
        int iIntValue;
        JSONObject jSONObject3;
        String str18;
        String str19;
        String string2;
        String str20;
        String[] strArrSplit2;
        int iIntValue2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        this.f10981a = 0;
        this.f10983b = null;
        this.f10985c = Double.MIN_VALUE;
        this.f10987d = Double.MIN_VALUE;
        this.f10989e = false;
        this.f10991f = Double.MIN_VALUE;
        this.f10993g = false;
        this.f10995h = 0.0f;
        this.f10997i = false;
        this.f10999j = 0.0f;
        this.f11003l = 0.0f;
        this.f11005m = -1;
        this.f11007n = 0.0f;
        this.f11009o = false;
        this.f11010p = -1;
        this.f11011q = -1.0f;
        this.f11012r = null;
        this.f11013s = false;
        this.f11014t = null;
        this.f11015u = null;
        this.f11016v = null;
        this.f11017w = null;
        this.f11018x = null;
        this.f11019y = false;
        this.f11020z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.f10982a0 = null;
        this.f10984b0 = null;
        this.f10986c0 = Double.MIN_VALUE;
        this.f10988d0 = Double.MIN_VALUE;
        this.f10990e0 = false;
        this.f10992f0 = null;
        this.f10994g0 = -1.0f;
        this.f10996h0 = -1.0d;
        this.f10998i0 = 0;
        this.f11000j0 = -1;
        this.f11004l0 = null;
        this.f11006m0 = null;
        this.f11008n0 = -1L;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            try {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("result");
                    int i7 = Integer.parseInt(jSONObject5.getString("error"));
                    setLocType(i7);
                    setTime(jSONObject5.getString("time"));
                    String str21 = "x";
                    try {
                        if (i7 == 61) {
                            JSONObject jSONObject6 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject7 = jSONObject6.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject7.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject7.getString("x")));
                            setRadius(Float.parseFloat(jSONObject6.getString("radius")));
                            setSpeed(Float.parseFloat(jSONObject6.getString("s")));
                            setDirection(Float.parseFloat(jSONObject6.getString("d")));
                            setSatelliteNumber(Integer.parseInt(jSONObject6.getString("n")));
                            if (jSONObject6.has("is_mock")) {
                                setMockGpsStrategy(jSONObject6.getInt("is_mock"));
                            }
                            if (jSONObject6.has("h")) {
                                try {
                                    setAltitude(jSONObject6.getDouble("h"));
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                if (jSONObject6.has("in_cn")) {
                                    setLocationWhere(Integer.parseInt(jSONObject6.getString("in_cn")));
                                } else {
                                    setLocationWhere(1);
                                }
                            } catch (Exception unused2) {
                            }
                            if (this.G == 0) {
                                setCoorType("wgs84");
                                return;
                            } else {
                                setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                return;
                            }
                        }
                        if (i7 == 161) {
                            JSONObject jSONObject8 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject9 = jSONObject8.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject9.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject9.getString("x")));
                            setRadius(Float.parseFloat(jSONObject8.getString("radius")));
                            if (jSONObject8.has("traffic")) {
                                setTraffic(jSONObject8.getString("traffic"));
                            }
                            if (jSONObject8.has("traffic_prop")) {
                                setTrafficConfidence(Float.parseFloat(jSONObject8.optString("traffic_prop")));
                            }
                            if (jSONObject8.has("is_station")) {
                                setIsTrafficStation(jSONObject8.optInt("is_station"));
                            }
                            if (jSONObject8.has("traffic_skip_prop")) {
                                setTrafficSkipProb(Float.parseFloat(jSONObject8.optString("traffic_skip_prop")));
                            }
                            if (jSONObject8.has("sema")) {
                                JSONObject jSONObject10 = jSONObject8.getJSONObject("sema");
                                if (jSONObject10.has("aptag")) {
                                    String string9 = jSONObject10.getString("aptag");
                                    if (!TextUtils.isEmpty(string9)) {
                                        this.f11016v = string9;
                                    } else {
                                        this.f11016v = "";
                                    }
                                }
                                if (jSONObject10.has("aptagd")) {
                                    JSONArray jSONArray = jSONObject10.getJSONObject("aptagd").getJSONArray("pois");
                                    ArrayList arrayList = new ArrayList();
                                    for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                                        JSONObject jSONObject11 = jSONArray.getJSONObject(i8);
                                        arrayList.add(new Poi(jSONObject11.getString("pid"), jSONObject11.getString("pname"), jSONObject11.getDouble("pr"), jSONObject11.has("tags") ? jSONObject11.getString("tags") : "", jSONObject11.has("addr") ? jSONObject11.getString("addr") : ""));
                                    }
                                    this.S = arrayList;
                                }
                                if (jSONObject10.has("poiregion")) {
                                    String string10 = jSONObject10.getString("poiregion");
                                    if (!TextUtils.isEmpty(string10)) {
                                        this.f11017w = string10;
                                    }
                                }
                                if (jSONObject10.has("poi_regions")) {
                                    JSONObject jSONObject12 = jSONObject10.getJSONObject("poi_regions");
                                    this.f10992f0 = new PoiRegion(jSONObject12.has("direction_desc") ? jSONObject12.getString("direction_desc") : "", jSONObject12.has("name") ? jSONObject12.getString("name") : "", jSONObject12.has("tag") ? jSONObject12.getString("tag") : "", jSONObject12.has("uid") ? jSONObject12.getString("uid") : "", jSONObject12.has("bid") ? jSONObject12.getString("bid") : "");
                                }
                                if (jSONObject10.has("regular")) {
                                    String string11 = jSONObject10.getString("regular");
                                    if (!TextUtils.isEmpty(string11)) {
                                        this.f11018x = string11;
                                    }
                                }
                            }
                            String str22 = ",";
                            if (jSONObject8.has("addr")) {
                                try {
                                    jSONObject = jSONObject8.getJSONObject("addr");
                                    z7 = true;
                                } catch (Exception unused3) {
                                    z7 = false;
                                    jSONObject = null;
                                }
                                if (jSONObject != null) {
                                    String string12 = jSONObject.has("city") ? jSONObject.getString("city") : "";
                                    String string13 = jSONObject.has("city_code") ? jSONObject.getString("city_code") : "";
                                    string = jSONObject.has("country") ? jSONObject.getString("country") : "";
                                    String string14 = jSONObject.has("country_code") ? jSONObject.getString("country_code") : "";
                                    String string15 = jSONObject.has("province") ? jSONObject.getString("province") : "";
                                    String str23 = string12;
                                    String string16 = jSONObject.has("district") ? jSONObject.getString("district") : "";
                                    String string17 = jSONObject.has("street") ? jSONObject.getString("street") : "";
                                    String string18 = jSONObject.has("street_number") ? jSONObject.getString("street_number") : "";
                                    String string19 = jSONObject.has("adcode") ? jSONObject.getString("adcode") : "";
                                    String string20 = jSONObject.has("town") ? jSONObject.getString("town") : null;
                                    String string21 = jSONObject.has("town_code") ? jSONObject.getString("town_code") : "";
                                    String str24 = string18;
                                    z8 = z7;
                                    str15 = string21;
                                    str6 = str24;
                                    str10 = str23;
                                    str12 = string14;
                                    str11 = "y";
                                    str13 = string15;
                                    str5 = string16;
                                    str7 = string13;
                                    str3 = string17;
                                    str16 = string19;
                                    str14 = string20;
                                } else {
                                    try {
                                        String[] strArrSplit3 = jSONObject8.getString("addr").split(",");
                                        int length = strArrSplit3.length;
                                        str2 = length > 0 ? strArrSplit3[0] : null;
                                        if (length > 1) {
                                            try {
                                                str4 = strArrSplit3[1];
                                            } catch (Exception e7) {
                                                e = e7;
                                                str3 = null;
                                                str4 = null;
                                                str5 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    try {
                                                        jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                        if (jSONObject2.has("area")) {
                                                            iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                            if (iIntValue == 0) {
                                                                setIndoorLocationSurpport(2);
                                                            } else if (iIntValue == 1) {
                                                                setIndoorLocationSurpport(1);
                                                            }
                                                        }
                                                        if (jSONObject2.has("support")) {
                                                            setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                        }
                                                        if (jSONObject2.has("inbldg")) {
                                                            this.O = jSONObject2.getString("inbldg");
                                                        }
                                                        if (jSONObject2.has("inbldgid")) {
                                                            this.P = jSONObject2.getString("inbldgid");
                                                        }
                                                        if (jSONObject2.has("polygon")) {
                                                            setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                        }
                                                        if (jSONObject2.has("ret_fields")) {
                                                            try {
                                                                for (String str25 : jSONObject2.getString("ret_fields").split("\\|")) {
                                                                    strArrSplit = str25.split("=");
                                                                    if (strArrSplit == null) {
                                                                    }
                                                                }
                                                            } catch (Exception unused4) {
                                                            }
                                                        }
                                                        if (jSONObject2.has("inout_ble")) {
                                                            iOptInt = jSONObject2.optInt("inout_ble");
                                                            setInOutStatus(iOptInt);
                                                            if (iOptInt == 1) {
                                                                setIsInIndoorPark(true);
                                                            } else {
                                                                setIsInIndoorPark(false);
                                                            }
                                                        } else {
                                                            setInOutStatus(-1);
                                                        }
                                                    } catch (Exception e8) {
                                                        e8.printStackTrace();
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    try {
                                                        if (string2.contains(str20)) {
                                                            iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                            Integer.valueOf(strArrSplit2[1]).getClass();
                                                            if (iIntValue2 > 0) {
                                                                this.f10990e0 = true;
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        th.printStackTrace();
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    try {
                                                        jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                        str18 = str21;
                                                        if (jSONObject3.has(str18)) {
                                                            str19 = str11;
                                                            if (jSONObject3.has(str19)) {
                                                                this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                                this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                            }
                                                        }
                                                    } catch (Throwable unused5) {
                                                        this.f10986c0 = Double.MIN_VALUE;
                                                        this.f10988d0 = Double.MIN_VALUE;
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str4 = null;
                                        }
                                        if (length > 2) {
                                            try {
                                                str5 = strArrSplit3[2];
                                            } catch (Exception e9) {
                                                e = e9;
                                                str3 = null;
                                                str5 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str5 = null;
                                        }
                                        if (length > 3) {
                                            try {
                                                str3 = strArrSplit3[3];
                                            } catch (Exception e10) {
                                                e = e10;
                                                str3 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str3 = null;
                                        }
                                        if (length > 4) {
                                            try {
                                                str6 = strArrSplit3[4];
                                            } catch (Exception e11) {
                                                e = e11;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str6 = null;
                                        }
                                        if (length > 5) {
                                            try {
                                                str7 = strArrSplit3[5];
                                            } catch (Exception e12) {
                                                e = e12;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str7 = null;
                                        }
                                        String str26 = str2;
                                        if (length > 6) {
                                            try {
                                                str8 = strArrSplit3[6];
                                            } catch (Exception e13) {
                                                e = e13;
                                                str2 = str26;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str8 = null;
                                        }
                                        if (length > 7) {
                                            try {
                                                str9 = strArrSplit3[7];
                                            } catch (Exception e14) {
                                                e = e14;
                                                str2 = str26;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                                if (z8) {
                                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                                    this.f11013s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string8 = jSONObject8.getString("floor");
                                                    this.A = string8;
                                                    if (TextUtils.isEmpty(string8)) {
                                                        this.A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string7 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        setUserIndoorState(Integer.valueOf(string7).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string6 = jSONObject8.getString("loctp");
                                                    this.H = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.H = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string5 = jSONObject8.getString("bldgid");
                                                    this.B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string4 = jSONObject8.getString("bldg");
                                                    this.C = string4;
                                                    if (TextUtils.isEmpty(string4)) {
                                                        this.C = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.D = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string3 = jSONObject8.getString("ibav");
                                                    if (TextUtils.isEmpty(string3)) {
                                                        this.F = 0;
                                                    } else {
                                                        this.F = Integer.valueOf(string3).intValue();
                                                    }
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.O = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.P = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i6 < r4) {
                                                            strArrSplit = str25.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.G == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f10982a0 = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    str20 = str22;
                                                    if (string2.contains(str20)) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f10990e0 = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str18 = str21;
                                                    if (jSONObject3.has(str18)) {
                                                        str19 = str11;
                                                        if (jSONObject3.has(str19)) {
                                                            this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                                            this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("loc_nlp")) {
                                                    setSemanticParams(jSONObject8.getString("loc_nlp"));
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str9 = null;
                                        }
                                        if (length > 8) {
                                            try {
                                                str17 = strArrSplit3[8];
                                            } catch (Exception e15) {
                                                e = e15;
                                                str2 = str26;
                                                e.printStackTrace();
                                                str10 = str4;
                                                str11 = "y";
                                                z8 = false;
                                                string = str8;
                                                str12 = str9;
                                                str13 = str2;
                                                str14 = null;
                                                str15 = null;
                                                str16 = null;
                                            }
                                        } else {
                                            str17 = null;
                                        }
                                        str13 = str26;
                                        str11 = "y";
                                        str10 = str4;
                                        string = str8;
                                        str15 = null;
                                        z8 = true;
                                        str16 = str17;
                                        str12 = str9;
                                        str14 = null;
                                    } catch (Exception e16) {
                                        e = e16;
                                        str2 = null;
                                    }
                                }
                                if (z8) {
                                    this.f11020z = new Address.Builder().country(string).countryCode(str12).province(str13).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str16).town(str14).townCode(str15).build();
                                    this.f11013s = true;
                                }
                            } else {
                                str22 = ",";
                                str11 = "y";
                                str21 = "x";
                                this.f11013s = false;
                                setAddrStr(null);
                            }
                            if (jSONObject8.has("floor")) {
                                string8 = jSONObject8.getString("floor");
                                this.A = string8;
                                if (TextUtils.isEmpty(string8)) {
                                    this.A = null;
                                }
                            }
                            if (jSONObject8.has("indoor")) {
                                string7 = jSONObject8.getString("indoor");
                                if (!TextUtils.isEmpty(string7)) {
                                    setUserIndoorState(Integer.valueOf(string7).intValue());
                                }
                            }
                            if (jSONObject8.has("loctp")) {
                                string6 = jSONObject8.getString("loctp");
                                this.H = string6;
                                if (TextUtils.isEmpty(string6)) {
                                    this.H = null;
                                }
                            }
                            if (jSONObject8.has("bldgid")) {
                                string5 = jSONObject8.getString("bldgid");
                                this.B = string5;
                                if (TextUtils.isEmpty(string5)) {
                                    this.B = null;
                                }
                            }
                            if (jSONObject8.has("bldg")) {
                                string4 = jSONObject8.getString("bldg");
                                this.C = string4;
                                if (TextUtils.isEmpty(string4)) {
                                    this.C = null;
                                }
                            }
                            if (jSONObject8.has("acc")) {
                                this.D = jSONObject8.getDouble("acc");
                            }
                            if (jSONObject8.has("ibav")) {
                                string3 = jSONObject8.getString("ibav");
                                if (TextUtils.isEmpty(string3) && !string3.equals("0")) {
                                    this.F = Integer.valueOf(string3).intValue();
                                } else {
                                    this.F = 0;
                                }
                            }
                            if (jSONObject8.has("indoorflags")) {
                                jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                if (jSONObject2.has("area")) {
                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                    if (iIntValue == 0) {
                                        setIndoorLocationSurpport(2);
                                    } else if (iIntValue == 1) {
                                        setIndoorLocationSurpport(1);
                                    }
                                }
                                if (jSONObject2.has("support")) {
                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                }
                                if (jSONObject2.has("inbldg")) {
                                    this.O = jSONObject2.getString("inbldg");
                                }
                                if (jSONObject2.has("inbldgid")) {
                                    this.P = jSONObject2.getString("inbldgid");
                                }
                                if (jSONObject2.has("polygon")) {
                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                }
                                if (jSONObject2.has("ret_fields")) {
                                    while (i6 < r4) {
                                        strArrSplit = str25.split("=");
                                        if (strArrSplit == null && strArrSplit.length >= 2) {
                                            this.W.putString(strArrSplit[0], strArrSplit[1]);
                                        }
                                    }
                                }
                                if (jSONObject2.has("inout_ble")) {
                                    iOptInt = jSONObject2.optInt("inout_ble");
                                    setInOutStatus(iOptInt);
                                    if (iOptInt == 1) {
                                        setIsInIndoorPark(true);
                                    } else {
                                        setIsInIndoorPark(false);
                                    }
                                } else {
                                    setInOutStatus(-1);
                                }
                            }
                            if (jSONObject8.has("gpscs")) {
                                setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                            } else {
                                setGpsCheckStatus(0);
                            }
                            try {
                                if (jSONObject8.has("in_cn")) {
                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                } else {
                                    setLocationWhere(1);
                                }
                            } catch (Exception unused6) {
                            }
                            if (this.G == 0) {
                                setCoorType("wgs84");
                            } else {
                                setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                            }
                            if (jSONObject8.has("navi")) {
                                this.f10982a0 = jSONObject8.getString("navi");
                            }
                            if (jSONObject8.has("navi_client") && (string2 = jSONObject8.getString("navi_client")) != null) {
                                str20 = str22;
                                if (string2.contains(str20) && (strArrSplit2 = string2.split(str20)) != null && strArrSplit2.length >= 2) {
                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                    if (iIntValue2 > 0) {
                                        this.f10990e0 = true;
                                    }
                                }
                            }
                            if (jSONObject8.has("nrl_point")) {
                                jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                str18 = str21;
                                if (jSONObject3.has(str18)) {
                                    str19 = str11;
                                    if (jSONObject3.has(str19)) {
                                        this.f10986c0 = Double.parseDouble(jSONObject3.getString(str19));
                                        this.f10988d0 = Double.parseDouble(jSONObject3.getString(str18));
                                    }
                                }
                            }
                            if (jSONObject8.has("loc_nlp")) {
                                setSemanticParams(jSONObject8.getString("loc_nlp"));
                                return;
                            }
                            return;
                        }
                        if (i7 != 66 && i7 != 68) {
                            if (i7 == 167) {
                                setLocationWhere(2);
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject13 = jSONObject4.getJSONObject("content");
                        JSONObject jSONObject14 = jSONObject13.getJSONObject("point");
                        setLatitude(Double.parseDouble(jSONObject14.getString("y")));
                        setLongitude(Double.parseDouble(jSONObject14.getString("x")));
                        setRadius(Float.parseFloat(jSONObject13.getString("radius")));
                        a(Boolean.valueOf(Boolean.parseBoolean(jSONObject13.getString("isCellChanged"))));
                        setCoorType(BDLOCATION_COOR_TYPE_GCJ02);
                    } catch (Exception e17) {
                        e = e17;
                        z6 = false;
                        e.printStackTrace();
                        r6 = z6;
                        this.f10981a = r6;
                        this.f11013s = r6;
                    }
                } catch (Exception e18) {
                    e = e18;
                    z6 = false;
                }
            } catch (Error e19) {
                e19.printStackTrace();
                r6 = 0;
                this.f10981a = r6;
                this.f11013s = r6;
            }
        } catch (Exception e20) {
            e = e20;
            z6 = false;
        }
    }
}
