package ht;

import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\"\u0010\u0011\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\"\u0010\u0013\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00158\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lht/a;", "", "<init>", "()V", "", "shortUUID", "J", "getShortUUID$hawkeye_headless_agt_release", "()J", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "serviceUUID", "Ljava/util/UUID;", "f", "()Ljava/util/UUID;", "characteristicTXUUID", "c", "characteristicRXUUID", "b", "amazonCharacteristicsDescriptorUUID", "a", "", "messageId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "correlationToken", "d", "token", "g", "INTERFACE_VERSION", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    public static final String INTERFACE_VERSION = "3.0";

    @NotNull
    private static final String correlationToken;

    @NotNull
    private static final String messageId;

    @NotNull
    private static final String token;

    @NotNull
    public static final a INSTANCE = new a();
    private static final long shortUUID = 65027;
    private static final UUID serviceUUID = UUID.fromString("0000FE03-0000-1000-8000-00805F9B34FB");
    private static final UUID characteristicTXUUID = UUID.fromString("F04EB177-3005-43A7-AC61-A390DDF83076");
    private static final UUID characteristicRXUUID = UUID.fromString("2BEEA05B-1879-4BB4-8A2F-72641F82420B");
    private static final UUID amazonCharacteristicsDescriptorUUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        messageId = StringsKt.replace$default(string, APCommerceConstants.DATE_SEPARATOR, "", false, 4, (Object) null);
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        correlationToken = StringsKt.replace$default(string2, APCommerceConstants.DATE_SEPARATOR, "", false, 4, (Object) null);
        String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        token = StringsKt.replace$default(string3, APCommerceConstants.DATE_SEPARATOR, "", false, 4, (Object) null);
    }

    private a() {
    }

    public final UUID a() {
        return amazonCharacteristicsDescriptorUUID;
    }

    public final UUID b() {
        return characteristicRXUUID;
    }

    public final UUID c() {
        return characteristicTXUUID;
    }

    @NotNull
    public final String d() {
        return correlationToken;
    }

    @NotNull
    public final String e() {
        return messageId;
    }

    public final UUID f() {
        return serviceUUID;
    }

    @NotNull
    public final String g() {
        return token;
    }
}
