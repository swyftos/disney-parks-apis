package ak;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nBitmapHash.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapHash.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/BitmapHash\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,105:1\n117#2:106\n125#2:107\n133#2:108\n141#2:109\n*S KotlinDebug\n*F\n+ 1 BitmapHash.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/BitmapHash\n*L\n100#1:106\n101#1:107\n102#1:108\n103#1:109\n*E\n"})
public final class ve {

    @NotNull
    public final yg a;
    public final int b;
    public final int c;

    @Nullable
    public final Boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    /* JADX WARN: Multi-variable type inference failed */
    public ve(@NotNull yg ygVar, @NotNull yi.c cVar) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(ygVar, "perceptualHash");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        this.a = ygVar;
        int width = cVar.getWidth();
        this.b = width;
        int height = cVar.getHeight();
        this.c = height;
        Boolean isMasked = cVar.getIsMasked();
        this.d = isMasked;
        String hexString = Integer.toHexString((Intrinsics.areEqual(isMasked, Boolean.TRUE) ? 1 : 0) + (((((ygVar.hashCode() * 31) + width) * 31) + height) * 31));
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Object[] objArr = cVar.getVisibilityPercentage() == 1.0f ? (char) 1 : (char) 2;
        if (objArr == 1) {
            str = "wpm";
        } else {
            if (objArr != 2) {
                throw null;
            }
            str = "wpl";
        }
        this.e = str;
        CharSequence text = cVar.getText();
        String string = text != null ? text.toString() : null;
        string = string == null ? ResidentOffersDataFactory.EMPTY_STRING : string;
        this.f = string;
        if (string.length() == 0) {
            str2 = hexString + '.' + str;
        } else {
            str2 = hexString + '.' + str + '.' + Integer.toHexString(string.hashCode());
        }
        this.g = str2;
    }

    public final boolean a(@NotNull ve veVar) {
        Intrinsics.checkNotNullParameter(veVar, "otherBitmapHash");
        if (Intrinsics.areEqual(veVar.d, this.d) && this.b == veVar.b && this.c == veVar.c) {
            int i = this.a.c;
            int i2 = veVar.a.c;
            if (Math.abs(((i >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH) - ((i2 >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH)) <= 8 && Math.abs(((i >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH) - ((i2 >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH)) <= 8 && Math.abs(((i >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH) - ((i2 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH)) <= 8 && Math.abs((i & ApduCommand.APDU_DATA_MAX_LENGTH) - (i2 & ApduCommand.APDU_DATA_MAX_LENGTH)) <= 8 && Intrinsics.areEqual(this.f, veVar.f) && Intrinsics.areEqual(this.e, veVar.e)) {
                long j = this.a.a;
                long j2 = veVar.a.a;
                int i3 = 0;
                for (int i4 = 0; i4 < 64; i4++) {
                    i3 += (int) ULong.constructor-impl(ULong.constructor-impl(ULong.constructor-impl(j2 >>> i4) & 1) ^ ULong.constructor-impl(ULong.constructor-impl(j >>> i4) & 1));
                }
                if (i3 <= 16) {
                    long j3 = this.a.b;
                    long j4 = veVar.a.b;
                    int i5 = 0;
                    for (int i10 = 0; i10 < 64; i10++) {
                        i5 += (int) ULong.constructor-impl(ULong.constructor-impl(ULong.constructor-impl(j3 >>> i10) & 1) ^ ULong.constructor-impl(ULong.constructor-impl(j4 >>> i10) & 1));
                    }
                    if (i5 <= 16) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
