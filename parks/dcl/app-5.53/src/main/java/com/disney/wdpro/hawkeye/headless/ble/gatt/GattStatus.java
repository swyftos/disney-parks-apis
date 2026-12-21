package com.disney.wdpro.hawkeye.headless.ble.gatt;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JvmInline
public final class GattStatus {
    private final int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GattStatus m9725boximpl(int i) {
        return new GattStatus(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m9726constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m9727equalsimpl(int i, Object obj) {
        return (obj instanceof GattStatus) && i == ((GattStatus) obj).getValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m9728equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m9729hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public boolean equals(Object obj) {
        return m9727equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m9729hashCodeimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    private /* synthetic */ GattStatus(int i) {
        this.value = i;
    }

    public String toString() {
        return m9730toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m9730toStringimpl(int i) {
        String str;
        if (i != 257) {
            switch (i) {
                case 0:
                    str = "GATT_SUCCESS";
                    break;
                case 1:
                    str = "GATT_INVALID_HANDLE";
                    break;
                case 2:
                    str = "GATT_READ_NOT_PERMITTED";
                    break;
                case 3:
                    str = "GATT_WRITE_NOT_PERMITTED";
                    break;
                case 4:
                    str = "GATT_INVALID_PDU";
                    break;
                case 5:
                    str = "GATT_INSUFFICIENT_AUTHENTICATION";
                    break;
                case 6:
                    str = "GATT_REQUEST_NOT_SUPPORTED";
                    break;
                case 7:
                    str = "GATT_INVALID_OFFSET";
                    break;
                case 8:
                    str = "GATT_INSUF_AUTHORIZATION";
                    break;
                case 9:
                    str = "GATT_PREPARE_Q_FULL";
                    break;
                case 10:
                    str = "GATT_NOT_FOUND";
                    break;
                case 11:
                    str = "GATT_NOT_LONG";
                    break;
                case 12:
                    str = "GATT_INSUF_KEY_SIZE";
                    break;
                case 13:
                    str = "GATT_INVALID_ATTRIBUTE";
                    break;
                case 14:
                    str = "GATT_ERR_UNLIKELY";
                    break;
                case 15:
                    str = "GATT_INSUFFICIENT_ENCRYPTION";
                    break;
                case 16:
                    str = "GATT_UNSUPPORT_GRP_TYPE";
                    break;
                case 17:
                    str = "GATT_INSUF_RESOURCE";
                    break;
                default:
                    switch (i) {
                        case 128:
                            str = "GATT_NO_RESOURCES";
                            break;
                        case 129:
                            str = "GATT_INTERNAL_ERROR";
                            break;
                        case 130:
                            str = "GATT_WRONG_STATE";
                            break;
                        case 131:
                            str = "GATT_DB_FULL";
                            break;
                        case 132:
                            str = "GATT_BUSY";
                            break;
                        case 133:
                            str = "GATT_ERROR";
                            break;
                        case 134:
                            str = "GATT_CMD_STARTED";
                            break;
                        case 135:
                            str = "GATT_ILLEGAL_PARAMETER";
                            break;
                        case 136:
                            str = "GATT_PENDING";
                            break;
                        case 137:
                            str = "GATT_AUTH_FAIL";
                            break;
                        case 138:
                            str = "GATT_MORE";
                            break;
                        case 139:
                            str = "GATT_INVALID_CFG";
                            break;
                        case 140:
                            str = "GATT_SERVICE_STARTED";
                            break;
                        case 141:
                            str = "GATT_ENCRYPED_NO_MITM";
                            break;
                        case 142:
                            str = "GATT_NOT_ENCRYPTED";
                            break;
                        case 143:
                            str = "GATT_CONNECTION_CONGESTED";
                            break;
                        default:
                            switch (i) {
                                case 253:
                                    str = "GATT_CCC_CFG_ERR";
                                    break;
                                case 254:
                                    str = "GATT_PRC_IN_PROGRESS";
                                    break;
                                case 255:
                                    str = "GATT_OUT_OF_RANGE";
                                    break;
                                default:
                                    str = "GATT_UNKNOWN";
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            str = "GATT_FAILURE";
        }
        return str + '(' + i + ')';
    }
}
