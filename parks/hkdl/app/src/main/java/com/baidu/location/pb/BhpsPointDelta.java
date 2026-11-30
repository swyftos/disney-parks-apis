package com.baidu.location.pb;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.NodeType;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class BhpsPointDelta extends e {
    public static final int ALTITUDE_FIELD_NUMBER = 12;
    public static final int DELTA_LATITUDE_FIELD_NUMBER = 2;
    public static final int DELTA_LONGITUDE_FIELD_NUMBER = 1;
    public static final int DRIVER_STATE_FIELD_NUMBER = 9;
    public static final int GPS_ANGLE_FIELD_NUMBER = 4;
    public static final int GPS_SPEED_FIELD_NUMBER = 3;
    public static final int GPS_STAT_FIELD_NUMBER = 6;
    public static final int GPS_TIME_FIELD_NUMBER = 5;
    public static final int HEIGHT_FIELD_NUMBER = 11;
    public static final int LOCATION_RADIUS_FIELD_NUMBER = 10;
    public static final int TURN_DIR_FIELD_NUMBER = 7;
    public static final int TURN_DIST_FIELD_NUMBER = 8;
    public static final int WALKING_STATE_FIELD_NUMBER = 13;
    private boolean hasAltitude;
    private boolean hasDeltaLatitude;
    private boolean hasDeltaLongitude;
    private boolean hasDriverState;
    private boolean hasGpsAngle;
    private boolean hasGpsSpeed;
    private boolean hasGpsStat;
    private boolean hasGpsTime;
    private boolean hasHeight;
    private boolean hasLocationRadius;
    private boolean hasTurnDir;
    private boolean hasTurnDist;
    private boolean hasWalkingState;
    private double deltaLongitude_ = 0.0d;
    private double deltaLatitude_ = 0.0d;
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

    public static BhpsPointDelta parseFrom(b bVar) throws IOException {
        return new BhpsPointDelta().m11mergeFrom(bVar);
    }

    public final BhpsPointDelta clear() {
        clearDeltaLongitude();
        clearDeltaLatitude();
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

    public BhpsPointDelta clearAltitude() {
        this.hasAltitude = false;
        this.altitude_ = 0;
        return this;
    }

    public BhpsPointDelta clearDeltaLatitude() {
        this.hasDeltaLatitude = false;
        this.deltaLatitude_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearDeltaLongitude() {
        this.hasDeltaLongitude = false;
        this.deltaLongitude_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearDriverState() {
        this.hasDriverState = false;
        this.driverState_ = 0;
        return this;
    }

    public BhpsPointDelta clearGpsAngle() {
        this.hasGpsAngle = false;
        this.gpsAngle_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearGpsSpeed() {
        this.hasGpsSpeed = false;
        this.gpsSpeed_ = 0.0d;
        return this;
    }

    public BhpsPointDelta clearGpsStat() {
        this.hasGpsStat = false;
        this.gpsStat_ = 0;
        return this;
    }

    public BhpsPointDelta clearGpsTime() {
        this.hasGpsTime = false;
        this.gpsTime_ = 0L;
        return this;
    }

    public BhpsPointDelta clearHeight() {
        this.hasHeight = false;
        this.height_ = 0;
        return this;
    }

    public BhpsPointDelta clearLocationRadius() {
        this.hasLocationRadius = false;
        this.locationRadius_ = 0;
        return this;
    }

    public BhpsPointDelta clearTurnDir() {
        this.hasTurnDir = false;
        this.turnDir_ = 0;
        return this;
    }

    public BhpsPointDelta clearTurnDist() {
        this.hasTurnDist = false;
        this.turnDist_ = 0;
        return this;
    }

    public BhpsPointDelta clearWalkingState() {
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

    public double getDeltaLatitude() {
        return this.deltaLatitude_;
    }

    public double getDeltaLongitude() {
        return this.deltaLongitude_;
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

    public int getLocationRadius() {
        return this.locationRadius_;
    }

    public int getSerializedSize() {
        int iF = hasDeltaLongitude() ? c.f(1, getDeltaLongitude()) : 0;
        if (hasDeltaLatitude()) {
            iF += c.f(2, getDeltaLatitude());
        }
        if (hasGpsSpeed()) {
            iF += c.f(3, getGpsSpeed());
        }
        if (hasGpsAngle()) {
            iF += c.f(4, getGpsAngle());
        }
        if (hasGpsTime()) {
            iF += c.w(5, getGpsTime());
        }
        if (hasGpsStat()) {
            iF += c.u(6, getGpsStat());
        }
        if (hasTurnDir()) {
            iF += c.u(7, getTurnDir());
        }
        if (hasTurnDist()) {
            iF += c.u(8, getTurnDist());
        }
        if (hasDriverState()) {
            iF += c.u(9, getDriverState());
        }
        if (hasLocationRadius()) {
            iF += c.u(10, getLocationRadius());
        }
        if (hasHeight()) {
            iF += c.u(11, getHeight());
        }
        if (hasAltitude()) {
            iF += c.h(12, getAltitude());
        }
        if (hasWalkingState()) {
            iF += c.h(13, getWalkingState());
        }
        this.cachedSize = iF;
        return iF;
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

    public boolean hasDeltaLatitude() {
        return this.hasDeltaLatitude;
    }

    public boolean hasDeltaLongitude() {
        return this.hasDeltaLongitude;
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

    public boolean hasLocationRadius() {
        return this.hasLocationRadius;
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
        return this.hasDeltaLongitude && this.hasDeltaLatitude && this.hasGpsTime && this.hasGpsStat && this.hasHeight;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public BhpsPointDelta m11mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            switch (iU) {
                case 0:
                    break;
                case 9:
                    setDeltaLongitude(bVar.i());
                    break;
                case 17:
                    setDeltaLatitude(bVar.i());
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

    public BhpsPointDelta setAltitude(int i) {
        this.hasAltitude = true;
        this.altitude_ = i;
        return this;
    }

    public BhpsPointDelta setDeltaLatitude(double d) {
        this.hasDeltaLatitude = true;
        this.deltaLatitude_ = d;
        return this;
    }

    public BhpsPointDelta setDeltaLongitude(double d) {
        this.hasDeltaLongitude = true;
        this.deltaLongitude_ = d;
        return this;
    }

    public BhpsPointDelta setDriverState(int i) {
        this.hasDriverState = true;
        this.driverState_ = i;
        return this;
    }

    public BhpsPointDelta setGpsAngle(double d) {
        this.hasGpsAngle = true;
        this.gpsAngle_ = d;
        return this;
    }

    public BhpsPointDelta setGpsSpeed(double d) {
        this.hasGpsSpeed = true;
        this.gpsSpeed_ = d;
        return this;
    }

    public BhpsPointDelta setGpsStat(int i) {
        this.hasGpsStat = true;
        this.gpsStat_ = i;
        return this;
    }

    public BhpsPointDelta setGpsTime(long j) {
        this.hasGpsTime = true;
        this.gpsTime_ = j;
        return this;
    }

    public BhpsPointDelta setHeight(int i) {
        this.hasHeight = true;
        this.height_ = i;
        return this;
    }

    public BhpsPointDelta setLocationRadius(int i) {
        this.hasLocationRadius = true;
        this.locationRadius_ = i;
        return this;
    }

    public BhpsPointDelta setTurnDir(int i) {
        this.hasTurnDir = true;
        this.turnDir_ = i;
        return this;
    }

    public BhpsPointDelta setTurnDist(int i) {
        this.hasTurnDist = true;
        this.turnDist_ = i;
        return this;
    }

    public BhpsPointDelta setWalkingState(int i) {
        this.hasWalkingState = true;
        this.walkingState_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasDeltaLongitude()) {
            cVar.G(1, getDeltaLongitude());
        }
        if (hasDeltaLatitude()) {
            cVar.G(2, getDeltaLatitude());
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

    public static BhpsPointDelta parseFrom(byte[] bArr) throws d {
        return (BhpsPointDelta) new BhpsPointDelta().mergeFrom(bArr);
    }
}
