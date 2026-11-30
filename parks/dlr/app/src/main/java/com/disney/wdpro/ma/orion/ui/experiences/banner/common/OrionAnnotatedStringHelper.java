package com.disney.wdpro.ma.orion.ui.experiences.banner.common;

import j3.e;
import j3.p2;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0019\u001a\u00020\u0018*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u0018*\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJM\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "", "<init>", "()V", "", "description", "spanContent1", "spanContent2", "Lj3/p2;", "messageStyle", "spanStyle1", "spanStyle2", "Lj3/e;", "getSpanAnnotatedString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lj3/p2;Lj3/p2;Lj3/p2;)Lj3/e;", "content", "style", "getAnnotatedString", "(Ljava/lang/String;Lj3/p2;)Lj3/e;", "Lj3/e$b;", "", "startSpan", "endSpan", "spanContent", "", "getAnnotatedMessage", "(Lj3/e$b;IILjava/lang/String;Lj3/p2;)V", "getMessage", "(Lj3/e$b;Ljava/lang/String;Lj3/p2;)V", "message", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionAnnotatedStringHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionAnnotatedStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,113:1\n1#2:114\n1574#3:115\n1574#3:116\n1394#3,6:117\n*S KotlinDebug\n*F\n+ 1 OrionAnnotatedStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper\n*L\n69#1:115\n88#1:116\n107#1:117,6\n*E\n"})
public final class OrionAnnotatedStringHelper {
    public static final int $stable = 0;

    @Inject
    public OrionAnnotatedStringHelper() {
    }

    public static /* synthetic */ e getAnnotatedMessage$default(OrionAnnotatedStringHelper orionAnnotatedStringHelper, String str, String str2, String str3, p2 p2Var, p2 p2Var2, p2 p2Var3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            p2Var2 = null;
        }
        if ((i & 32) != 0) {
            p2Var3 = null;
        }
        return orionAnnotatedStringHelper.getAnnotatedMessage(str, str2, str3, p2Var, p2Var2, p2Var3);
    }

    private final e getAnnotatedString(String content, p2 style) {
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        getMessage(bVar, content, style);
        return bVar.x();
    }

    private final void getMessage(e.b bVar, String str, p2 p2Var) {
        int iW = bVar.w(p2Var);
        try {
            bVar.n(str);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iW);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    private final e getSpanAnnotatedString(String description, String spanContent1, String spanContent2, p2 messageStyle, p2 spanStyle1, p2 spanStyle2) {
        int iIntValue;
        int length;
        int iIntValue2;
        int length2;
        if (spanContent1 != null) {
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(description, spanContent1, 0, false, 6, (Object) null));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
                length = spanContent1.length() + iIntValue;
            } else {
                iIntValue = 0;
                length = 0;
            }
        } else {
            iIntValue = 0;
            length = 0;
        }
        if (spanContent2 != null) {
            Integer numValueOf2 = Integer.valueOf(StringsKt.indexOf$default(description, spanContent2, 0, false, 6, (Object) null));
            if (numValueOf2.intValue() == -1) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
                length2 = spanContent2.length() + iIntValue2;
            } else {
                iIntValue2 = 0;
                length2 = 0;
            }
        } else {
            iIntValue2 = 0;
            length2 = 0;
        }
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        getMessage(bVar, description, messageStyle);
        if (spanContent1 != null && spanStyle1 != null) {
            getAnnotatedMessage(bVar, iIntValue, length, spanContent1, spanStyle1);
        }
        if (spanContent2 != null && spanStyle2 != null) {
            getAnnotatedMessage(bVar, iIntValue2, length2, spanContent2, spanStyle2);
        }
        return bVar.x();
    }

    static /* synthetic */ e getSpanAnnotatedString$default(OrionAnnotatedStringHelper orionAnnotatedStringHelper, String str, String str2, String str3, p2 p2Var, p2 p2Var2, p2 p2Var3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            p2Var2 = null;
        }
        if ((i & 32) != 0) {
            p2Var3 = null;
        }
        return orionAnnotatedStringHelper.getSpanAnnotatedString(str, str2, str3, p2Var, p2Var2, p2Var3);
    }

    @NotNull
    public final e getAnnotatedMessage(@NotNull String message, @Nullable String spanContent1, @Nullable String spanContent2, @NotNull p2 messageStyle, @Nullable p2 spanStyle1, @Nullable p2 spanStyle2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageStyle, "messageStyle");
        boolean z = false;
        boolean z2 = (spanContent1 == null || spanContent1.length() == 0 || spanStyle1 == null) ? false : true;
        if (spanContent2 != null && spanContent2.length() != 0 && spanStyle2 != null) {
            z = true;
        }
        if (z2) {
            return getSpanAnnotatedString$default(this, message, spanContent1, null, messageStyle, spanStyle1, null, 36, null);
        }
        return z ? getSpanAnnotatedString(message, spanContent1, spanContent2, messageStyle, spanStyle1, spanStyle2) : getAnnotatedString(message, messageStyle);
    }

    private final void getAnnotatedMessage(e.b bVar, int i, int i2, String str, p2 p2Var) {
        bVar.f(p2Var, i, i2);
        bVar.d("TEXT", str, i, i2);
    }
}
