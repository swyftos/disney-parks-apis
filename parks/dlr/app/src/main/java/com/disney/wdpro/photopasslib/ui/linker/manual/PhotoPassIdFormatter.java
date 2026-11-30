package com.disney.wdpro.photopasslib.ui.linker.manual;

import com.google.common.base.s;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdFormatter;", "", "charsPerSection", "", "totalSections", "<init>", "(II)V", "format", "", "input", "", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassIdFormatter {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final char ID_SEPERATOR = ' ';
    private final int charsPerSection;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdFormatter$Companion;", "", "<init>", "()V", "ID_SEPERATOR", "", "separateIdByCommasForAccessibility", "", "IDNumber", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String separateIdByCommasForAccessibility(@Nullable String IDNumber) {
            char c;
            if (y.b(IDNumber)) {
                return IDNumber;
            }
            Intrinsics.checkNotNull(IDNumber);
            char[] charArray = IDNumber.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            StringBuilder sb = new StringBuilder();
            int length = charArray.length - 1;
            for (int i = 0; i < length; i++) {
                if (y.b(String.valueOf(charArray[i])) || (c = charArray[i]) == ' ') {
                    sb.append(charArray[i]);
                } else {
                    sb.append(c);
                    sb.append(",");
                }
            }
            sb.append(charArray[charArray.length - 1]);
            return sb.toString();
        }

        private Companion() {
        }
    }

    public PhotoPassIdFormatter(int i, int i2) {
        s.p(i > 0, "Characters per section should be greater than 0", new Object[0]);
        s.p(i2 > 0, "Characters per section should be greater than 0", new Object[0]);
        this.charsPerSection = i;
    }

    @JvmStatic
    @Nullable
    public static final String separateIdByCommasForAccessibility(@Nullable String str) {
        return INSTANCE.separateIdByCommasForAccessibility(str);
    }

    @NotNull
    public final String format(@NotNull CharSequence input) {
        Intrinsics.checkNotNullParameter(input, "input");
        s.u(input, "input shouldn't be null", new Object[0]);
        StringBuilder sb = new StringBuilder();
        int i = this.charsPerSection;
        int length = input.length();
        int i2 = i;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = input.charAt(i4);
            if (cCharAt != ' ' || i2 == i3) {
                if (i2 == i3 && cCharAt != ' ') {
                    sb.append(ID_SEPERATOR);
                    i3++;
                }
                if (i3 >= i2) {
                    i2 += this.charsPerSection + 1;
                }
                sb.append(cCharAt);
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
