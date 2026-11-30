package bu;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000f"}, d2 = {"Lbu/h;", "", "", "value", "b", "(I)I", "", "f", "(I)Ljava/lang/String;", "e", "other", "", "c", "(ILjava/lang/Object;)Z", "I", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
public final class h {
    private final int value;

    private /* synthetic */ h(int i) {
        this.value = i;
    }

    public static final /* synthetic */ h a(int i) {
        return new h(i);
    }

    public static int b(int i) {
        return i;
    }

    public static boolean c(int i, Object obj) {
        return (obj instanceof h) && i == ((h) obj).getValue();
    }

    public static final boolean d(int i, int i2) {
        return i == i2;
    }

    public static int e(int i) {
        return Integer.hashCode(i);
    }

    @NotNull
    public static String f(int i) {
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
                        case RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM /* 128 */:
                            str = "GATT_NO_RESOURCES";
                            break;
                        case RecyclerViewConstants.BUTTON_ITEM /* 129 */:
                            str = "GATT_INTERNAL_ERROR";
                            break;
                        case RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM /* 130 */:
                            str = "GATT_WRONG_STATE";
                            break;
                        case RecyclerViewConstants.PASS_AND_GUESTS_INFO_ITEM /* 131 */:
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
        return str + "(" + i + ")";
    }

    public boolean equals(Object obj) {
        return c(this.value, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return e(this.value);
    }

    @NotNull
    public String toString() {
        return f(this.value);
    }
}
