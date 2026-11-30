package com.baidu.location.pb;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.NodeType;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class BhpsPointFirst extends e {
    public static final int ALTITUDE_FIELD_NUMBER = 12;
    public static final int DRIVER_STATE_FIELD_NUMBER = 9;
    public static final int GPS_ANGLE_FIELD_NUMBER = 4;
    public static final int GPS_SPEED_FIELD_NUMBER = 3;
    public static final int GPS_STAT_FIELD_NUMBER = 6;
    public static final int GPS_TIME_FIELD_NUMBER = 5;
    public static final int HEIGHT_FIELD_NUMBER = 11;
    public static final int LATITUDE_FIELD_NUMBER = 2;
    public static final int LOCATION_RADIUS_FIELD_NUMBER = 10;
    public static final int LONGITUDE_FIELD_NUMBER = 1;
    public static final int TURN_DIR_FIELD_NUMBER = 7;
    public static final int TURN_DIST_FIELD_NUMBER = 8;
    public static final int WALKING_STATE_FIELD_NUMBER = 13;
    private boolean hasAltitude;
    private boolean hasDriverState;
    private boolean hasGpsAngle;
    private boolean hasGpsSpeed;
    private boolean hasGpsStat;
    private boolean hasGpsTime;
    private boolean hasHeight;
    private boolean hasLatitude;
    private boolean hasLocationRadius;
    private boolean hasLongitude;
    private boolean hasTurnDir;
    private boolean hasTurnDist;
    private boolean hasWalkingState;
    private String longitude_ = "";
    private String latitude_ = "";
    private double gpsSpeed_ = 0.0d;
    private double gpsAngle_ = 0.0d;
    private long gpsTime_ = 0;
    private int gpsStat_ = 0;
    private int turnDir_ = 0;
    private int turnDist_ = 0;
    private int driverState_ = 0;
    private int locationRadius_ = 0;
    private int height_ = 0;
    private int altitude_ = 0;
    private int walkingState_ = 0;
    private int cachedSize = -1;

    public static BhpsPointFirst parseFrom(b bVar) throws IOException {
        return new BhpsPointFirst().m12mergeFrom(bVar);
    }

    public final BhpsPointFirst clear() {
        clearLongitude();
        clearLatitude();
        clearGpsSpeed();
        clearGpsAngle();
        clearGpsTime();
        clearGpsStat();
        clearTurnDir();
        clearTurnDist();
        clearDriverState();
        clearLocationRadius();
        clearHeight();
        clearAltitude();
        clearWalkingState();
        this.cachedSize = -1;
        return this;
    }

    public BhpsPointFirst clearAltitude() {
        this.hasAltitude = false;
        this.altitude_ = 0;
        return this;
    }

    public BhpsPointFirst clearDriverState() {
        this.hasDriverState = false;
        this.driverState_ = 0;
        return this;
    }

    public BhpsPointFirst clearGpsAngle() {
        this.hasGpsAngle = false;
        this.gpsAngle_ = 0.0d;
        return this;
    }

    public BhpsPointFirst clearGpsSpeed() {
        this.hasGpsSpeed = false;
        this.gpsSpeed_ = 0.0d;
        return this;
    }

    public BhpsPointFirst clearGpsStat() {
        this.hasGpsStat = false;
        this.gpsStat_ = 0;
        return this;
    }

    public BhpsPointFirst clearGpsTime() {
        this.hasGpsTime = false;
        this.gpsTime_ = 0L;
        return this;
    }

    public BhpsPointFirst clearHeight() {
        this.hasHeight = false;
        this.height_ = 0;
        return this;
    }

    public BhpsPointFirst clearLatitude() {
        this.hasLatitude = false;
        this.latitude_ = "";
        return this;
    }

    public BhpsPointFirst clearLocationRadius() {
        this.hasLocationRadius = false;
        this.locationRadius_ = 0;
        return this;
    }

    public BhpsPointFirst clearLongitude() {
        this.hasLongitude = false;
        this.longitude_ = "";
        return this;
    }

    public BhpsPointFirst clearTurnDir() {
        this.hasTurnDir = false;
        this.turnDir_ = 0;
        return this;
    }

    public BhpsPointFirst clearTurnDist() {
        this.hasTurnDist = false;
        this.turnDist_ = 0;
        return this;
    }

    public BhpsPointFirst clearWalkingState() {
        this.hasWalkingState = false;
        this.walkingState_ = 0;
        return this;
    }

    public int getAltitude() {
        return this.altitude_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getDriverState() {
        return this.driverState_;
    }

    public double getGpsAngle() {
        return this.gpsAngle_;
    }

    public double getGpsSpeed() {
        return this.gpsSpeed_;
    }

    public int getGpsStat() {
        return this.gpsStat_;
    }

    public long getGpsTime() {
        return this.gpsTime_;
    }

    public int getHeight() {
        return this.height_;
    }

    public String getLatitude() {
        return this.latitude_;
    }

    public int getLocationRadius() {
        return this.locationRadius_;
    }

    public String getLongitude() {
        return this.longitude_;
    }

    public int getSerializedSize() {
        int iR = hasLongitude() ? c.r(1, getLongitude()) : 0;
        if (hasLatitude()) {
            iR += c.r(2, getLatitude());
        }
        if (hasGpsSpeed()) {
            iR += c.f(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            iR += c.f(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            iR += c.w(5, getGpsTime());
        }
        if (hasGpsStat()) {
            iR += c.u(6, getGpsStat());
        }
        if (hasTurnDir()) {
            iR += c.u(7, getTurnDir());
        }
        if (hasTurnDist()) {
            iR += c.u(8, getTurnDist());
        }
        if (hasDriverState()) {
            iR += c.u(9, getDriverState());
        }
        if (hasLocationRadius()) {
            iR += c.u(10, getLocationRadius());
        }
        if (hasHeight()) {
            iR += c.u(11, getHeight());
        }
        if (hasAltitude()) {
            iR += c.h(12, getAltitude());
        }
        if (hasWalkingState()) {
            iR += c.h(13, getWalkingState());
        }
        this.cachedSize = iR;
        return iR;
    }

    public int getTurnDir() {
        return this.turnDir_;
    }

    public int getTurnDist() {
        return this.turnDist_;
    }

    public int getWalkingState() {
        return this.walkingState_;
    }

    public boolean hasAltitude() {
        return this.hasAltitude;
    }

    public boolean hasDriverState() {
        return this.hasDriverState;
    }

    public boolean hasGpsAngle() {
        return this.hasGpsAngle;
    }

    public boolean hasGpsSpeed() {
        return this.hasGpsSpeed;
    }

    public boolean hasGpsStat() {
        return this.hasGpsStat;
    }

    public boolean hasGpsTime() {
        return this.hasGpsTime;
    }

    public boolean hasHeight() {
        return this.hasHeight;
    }

    public boolean hasLatitude() {
        return this.hasLatitude;
    }

    public boolean hasLocationRadius() {
        return this.hasLocationRadius;
    }

    public boolean hasLongitude() {
        return this.hasLongitude;
    }

    public boolean hasTurnDir() {
        return this.hasTurnDir;
    }

    public boolean hasTurnDist() {
        return this.hasTurnDist;
    }

    public boolean hasWalkingState() {
        return this.hasWalkingState;
    }

    public final boolean isInitialized() {
        return this.hasLongitude && this.hasLatitude && this.hasGpsTime && this.hasGpsStat && this.hasHeight;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public BhpsPointFirst m12mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            switch (iU) {
                case 0:
                    break;
                case 10:
                    setLongitude(bVar.t());
                    break;
                case 18:
                    setLatitude(bVar.t());
                    break;
                case 25:
                    setGpsSpeed(bVar.i());
                    break;
                case 33:
                    setGpsAngle(bVar.i());
                    break;
                case 40:
                    setGpsTime(bVar.w());
                    break;
                case 48:
                    setGpsStat(bVar.v());
                    break;
                case 56:
                    setTurnDir(bVar.v());
                    break;
                case BmTrackAnimation.TRACK_BACKWARD /* 64 */:
                    setTurnDist(bVar.v());
                    break;
                case 72:
                    setDriverState(bVar.v());
                    break;
                case 80:
                    setLocationRadius(bVar.v());
                    break;
                case 88:
                    setHeight(bVar.v());
                    break;
                case 96:
                    setAltitude(bVar.j());
                    break;
                case NodeType.POI_ICON_ITEM /* 104 */:
                    setWalkingState(bVar.j());
                    break;
                default:
                    if (!parseUnknownField(bVar, iU)) {
                    }
                    break;
            }
        }
        return this;
    }

    public BhpsPointFirst setAltitude(int i) {
        this.hasAltitude = true;
        this.altitude_ = i;
        return this;
    }

    public BhpsPointFirst setDriverState(int i) {
        this.hasDriverState = true;
        this.driverState_ = i;
        return this;
    }

    public BhpsPointFirst setGpsAngle(double d) {
        this.hasGpsAngle = true;
        this.gpsAngle_ = d;
        return this;
    }

    public BhpsPointFirst setGpsSpeed(double d) {
        this.hasGpsSpeed = true;
        this.gpsSpeed_ = d;
        return this;
    }

    public BhpsPointFirst setGpsStat(int i) {
        this.hasGpsStat = true;
        this.gpsStat_ = i;
        return this;
    }

    public BhpsPointFirst setGpsTime(long j) {
        this.hasGpsTime = true;
        this.gpsTime_ = j;
        return this;
    }

    public BhpsPointFirst setHeight(int i) {
        this.hasHeight = true;
        this.height_ = i;
        return this;
    }

    public BhpsPointFirst setLatitude(String str) {
        this.hasLatitude = true;
        this.latitude_ = str;
        return this;
    }

    public BhpsPointFirst setLocationRadius(int i) {
        this.hasLocationRadius = true;
        this.locationRadius_ = i;
        return this;
    }

    public BhpsPointFirst setLongitude(String str) {
        this.hasLongitude = true;
        this.longitude_ = str;
        return this;
    }

    public BhpsPointFirst setTurnDir(int i) {
        this.hasTurnDir = true;
        this.turnDir_ = i;
        return this;
    }

    public BhpsPointFirst setTurnDist(int i) {
        this.hasTurnDist = true;
        this.turnDist_ = i;
        return this;
    }

    public BhpsPointFirst setWalkingState(int i) {
        this.hasWalkingState = true;
        this.walkingState_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasLongitude()) {
            cVar.X(1, getLongitude());
        }
        if (hasLatitude()) {
            cVar.X(2, getLatitude());
        }
        if (hasGpsSpeed()) {
            cVar.G(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            cVar.G(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            cVar.c0(5, getGpsTime());
        }
        if (hasGpsStat()) {
            cVar.a0(6, getGpsStat());
        }
        if (hasTurnDir()) {
            cVar.a0(7, getTurnDir());
        }
        if (hasTurnDist()) {
            cVar.a0(8, getTurnDist());
        }
        if (hasDriverState()) {
            cVar.a0(9, getDriverState());
        }
        if (hasLocationRadius()) {
            cVar.a0(10, getLocationRadius());
        }
        if (hasHeight()) {
            cVar.a0(11, getHeight());
        }
        if (hasAltitude()) {
            cVar.I(12, getAltitude());
        }
        if (hasWalkingState()) {
            cVar.I(13, getWalkingState());
        }
    }

    public static BhpsPointFirst parseFrom(byte[] bArr) throws d {
        return (BhpsPointFirst) new BhpsPointFirst().mergeFrom(bArr);
    }
}
