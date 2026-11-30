package com.disney.wdpro.support.views;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.support.dashboard.CTA;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 e2\u00020\u0001:\u0004fghiB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b,\u0010-J+\u00102\u001a\u00020\f2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\b2\u00103J/\u00108\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0014¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b>\u0010\u0014R\"\u0010?\u001a\u00020(8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010+R\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010I\u001a\u0004\bN\u0010OR\u001b\u0010S\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010I\u001a\u0004\bR\u0010OR\u001b\u0010W\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010I\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010VR\u001b\u0010^\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010I\u001a\u0004\b\\\u0010]R\u001b\u0010a\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010I\u001a\u0004\b`\u0010VR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006j"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setCommonProperties", "()V", "updateButtonRadius", "updateLargeButtonPadding", "Landroid/graphics/Canvas;", "canvas", "drawPeptasiaIcon", "(Landroid/graphics/Canvas;)V", "", "isPeptasiaStyleable", "()Z", "setButtonColors", "", "peptasiaIcon", "setPeptasiaIconInternal", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "", "peptasiaIconPosition", "()Lkotlin/Pair;", "Landroid/content/res/ColorStateList;", "colorStateList", "getIconColor", "(Landroid/content/res/ColorStateList;)I", "input", "isHexadecimal", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "buttonType", "setButtonType", "(Lcom/disney/wdpro/support/views/HyperionButton$b;)V", "setButtonTypeWithPeptasiaIcon", "(Lcom/disney/wdpro/support/views/HyperionButton$b;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/views/e0;", "backgroundColor", "textColor", "strokeColor", "setCustomColors", "(Lcom/disney/wdpro/support/views/e0;Lcom/disney/wdpro/support/views/e0;Lcom/disney/wdpro/support/views/e0;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "setButtonProperties", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "onDraw", "type", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "getType", "()Lcom/disney/wdpro/support/views/HyperionButton$b;", "setType", "Lcom/disney/wdpro/support/views/HyperionButton$a;", "size", "Lcom/disney/wdpro/support/views/HyperionButton$a;", "Landroid/graphics/Paint;", "peptasiaPaint$delegate", "Lkotlin/Lazy;", "getPeptasiaPaint", "()Landroid/graphics/Paint;", "peptasiaPaint", "primaryIconColors$delegate", "getPrimaryIconColors", "()Landroid/content/res/ColorStateList;", "primaryIconColors", "secondaryIconColors$delegate", "getSecondaryIconColors", "secondaryIconColors", "largeButtonHorizontalPadding$delegate", "getLargeButtonHorizontalPadding", "()I", "largeButtonHorizontalPadding", "largeButtonWithIconHorizontalPadding$delegate", "getLargeButtonWithIconHorizontalPadding", "largeButtonWithIconHorizontalPadding", "peptasiaIconSize$delegate", "getPeptasiaIconSize", "()F", "peptasiaIconSize", "peptasiaIconRightPadding$delegate", "getPeptasiaIconRightPadding", "peptasiaIconRightPadding", "Lcom/disney/wdpro/support/views/HyperionButton$d;", "peptasiaIconContext", "Lcom/disney/wdpro/support/views/HyperionButton$d;", "Companion", "c", "b", "a", "d", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HyperionButton extends AppCompatButton {

    @NotNull
    private static final String ANDROID_NAMESPACE = "http://schemas.android.com/apk/res/android";

    @NotNull
    private static final String CLICKABLE_PROPERTY = "clickable";

    @NotNull
    private static final Pattern HEXADECIMAL_PATTERN;

    /* JADX INFO: renamed from: largeButtonHorizontalPadding$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy largeButtonHorizontalPadding;

    /* JADX INFO: renamed from: largeButtonWithIconHorizontalPadding$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy largeButtonWithIconHorizontalPadding;

    @NotNull
    private PeptasiaIconContext peptasiaIconContext;

    /* JADX INFO: renamed from: peptasiaIconRightPadding$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy peptasiaIconRightPadding;

    /* JADX INFO: renamed from: peptasiaIconSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy peptasiaIconSize;

    /* JADX INFO: renamed from: peptasiaPaint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy peptasiaPaint;

    /* JADX INFO: renamed from: primaryIconColors$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy primaryIconColors;

    /* JADX INFO: renamed from: secondaryIconColors$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy secondaryIconColors;

    @NotNull
    private final a size;
    protected b type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$a;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "a", "SMALL", "MEDIUM", "LARGE", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        SMALL(0),
        MEDIUM(1),
        LARGE(2);

        private final int id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.disney.wdpro.support.views.HyperionButton$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$a$a;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/support/views/HyperionButton$a;", "a", "(I)Lcom/disney/wdpro/support/views/HyperionButton$a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionButton.kt\ncom/disney/wdpro/support/views/HyperionButton$ButtonSize$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(int id) {
                a aVar;
                a[] aVarArrValues = a.values();
                int length = aVarArrValues.length - 1;
                if (length < 0) {
                    aVar = null;
                    break;
                }
                while (true) {
                    int i = length - 1;
                    aVar = aVarArrValues[length];
                    if (aVar.getId() == id) {
                        break;
                    }
                    if (i < 0) {
                        aVar = null;
                        break;
                    }
                    length = i;
                }
                Intrinsics.checkNotNull(aVar);
                return aVar;
            }

            private Companion() {
            }
        }

        a(int i) {
            this.id = i;
        }

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$b;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "a", AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY, "SECONDARY", "TERTIARY", "TRANSACTIONAL", "CUSTOM", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        PRIMARY(0),
        SECONDARY(1),
        TERTIARY(2),
        TRANSACTIONAL(3),
        CUSTOM(4);

        private final int id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.disney.wdpro.support.views.HyperionButton$b$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$b$a;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "a", "(I)Lcom/disney/wdpro/support/views/HyperionButton$b;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionButton.kt\ncom/disney/wdpro/support/views/HyperionButton$ButtonType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final b a(int id) {
                b bVar;
                b[] bVarArrValues = b.values();
                int length = bVarArrValues.length - 1;
                if (length < 0) {
                    bVar = null;
                    break;
                }
                while (true) {
                    int i = length - 1;
                    bVar = bVarArrValues[length];
                    if (bVar.getId() == id) {
                        break;
                    }
                    if (i < 0) {
                        bVar = null;
                        break;
                    }
                    length = i;
                }
                Intrinsics.checkNotNull(bVar);
                return bVar;
            }

            private Companion() {
            }
        }

        b(int i) {
            this.id = i;
        }

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.HyperionButton$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$c;", "", "<init>", "()V", "Landroid/content/Context;", "baseContext", "Landroid/util/AttributeSet;", "attrs", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/content/Context;", "", "ANDROID_NAMESPACE", "Ljava/lang/String;", "CLICKABLE_PROPERTY", "Ljava/util/regex/Pattern;", "HEXADECIMAL_PATTERN", "Ljava/util/regex/Pattern;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Context a(@NotNull Context baseContext, @Nullable AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(baseContext, "baseContext");
            return (attrs == null || attrs.getStyleAttribute() != 0) ? baseContext : new androidx.appcompat.view.d(baseContext, h70.m.HyperionMediumButton);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.TRANSACTIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("\\p{XDigit}+");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        HEXADECIMAL_PATTERN = patternCompile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionButton(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(INSTANCE.a(context, attributeSet), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.peptasiaPaint = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.v
            public final Object invoke() {
                return HyperionButton.peptasiaPaint_delegate$lambda$0(context, this);
            }
        });
        this.primaryIconColors = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.w
            public final Object invoke() {
                return HyperionButton.primaryIconColors_delegate$lambda$0(context);
            }
        });
        this.secondaryIconColors = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.x
            public final Object invoke() {
                return HyperionButton.secondaryIconColors_delegate$lambda$0(context);
            }
        });
        this.largeButtonHorizontalPadding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.y
            public final Object invoke() {
                return Integer.valueOf(HyperionButton.largeButtonHorizontalPadding_delegate$lambda$0(context));
            }
        });
        this.largeButtonWithIconHorizontalPadding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.z
            public final Object invoke() {
                return Integer.valueOf(HyperionButton.largeButtonWithIconHorizontalPadding_delegate$lambda$0(context));
            }
        });
        this.peptasiaIconSize = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.a0
            public final Object invoke() {
                return Float.valueOf(HyperionButton.peptasiaIconSize_delegate$lambda$0(context));
            }
        });
        this.peptasiaIconRightPadding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.views.b0
            public final Object invoke() {
                return Integer.valueOf(HyperionButton.peptasiaIconRightPadding_delegate$lambda$0(context));
            }
        });
        this.peptasiaIconContext = new PeptasiaIconContext(null, null, 0, 7, null);
        setCommonProperties();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h70.n.HyperionButton, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setButtonType(b.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(h70.n.HyperionButton_button_type, b.CUSTOM.getId())));
        this.size = a.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(h70.n.HyperionButton_button_size, a.MEDIUM.getId()));
        setPeptasiaIconInternal(typedArrayObtainStyledAttributes.getString(h70.n.HyperionButton_peptasia_icon));
        setClickable(attributeSet != null ? attributeSet.getAttributeBooleanValue(ANDROID_NAMESPACE, CLICKABLE_PROPERTY, true) : true);
        setStateListAnimator(null);
        setButtonColors();
        updateLargeButtonPadding();
    }

    private final void drawPeptasiaIcon(Canvas canvas) {
        if (isPeptasiaStyleable()) {
            PeptasiaIconContext peptasiaIconContext = this.peptasiaIconContext;
            ColorStateList color = peptasiaIconContext.getColor();
            if (color != null) {
                getPeptasiaPaint().setColor(getIconColor(color));
            }
            Pair<Float, Float> pairPeptasiaIconPosition = peptasiaIconPosition();
            String icon = peptasiaIconContext.getIcon();
            if (icon != null) {
                canvas.drawText(icon, ((Number) pairPeptasiaIconPosition.getFirst()).floatValue(), ((Number) pairPeptasiaIconPosition.getSecond()).floatValue(), getPeptasiaPaint());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getIconColor(ColorStateList colorStateList) {
        if (isEnabled()) {
            return isPressed() ? colorStateList.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_pressed}, h70.c.transparent) : colorStateList.getColorForState(new int[]{R.attr.state_enabled, -16842919}, h70.c.transparent);
        }
        return colorStateList.getColorForState(new int[]{-16842910}, h70.c.transparent);
    }

    private final int getLargeButtonHorizontalPadding() {
        return ((Number) this.largeButtonHorizontalPadding.getValue()).intValue();
    }

    private final int getLargeButtonWithIconHorizontalPadding() {
        return ((Number) this.largeButtonWithIconHorizontalPadding.getValue()).intValue();
    }

    private final int getPeptasiaIconRightPadding() {
        return ((Number) this.peptasiaIconRightPadding.getValue()).intValue();
    }

    private final float getPeptasiaIconSize() {
        return ((Number) this.peptasiaIconSize.getValue()).floatValue();
    }

    private final Paint getPeptasiaPaint() {
        return (Paint) this.peptasiaPaint.getValue();
    }

    private final ColorStateList getPrimaryIconColors() {
        return (ColorStateList) this.primaryIconColors.getValue();
    }

    private final ColorStateList getSecondaryIconColors() {
        return (ColorStateList) this.secondaryIconColors.getValue();
    }

    private final boolean isHexadecimal(String input) {
        Matcher matcher = HEXADECIMAL_PATTERN.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return matcher.matches();
    }

    private final boolean isPeptasiaStyleable() {
        if (this.size == a.LARGE) {
            return (getType() == b.PRIMARY || getType() == b.SECONDARY) && this.peptasiaIconContext.getIcon() != null;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int largeButtonHorizontalPadding_delegate$lambda$0(Context context) {
        return context.getResources().getDimensionPixelSize(h70.d.hyperion_button_large_horizontal_padding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int largeButtonWithIconHorizontalPadding_delegate$lambda$0(Context context) {
        return context.getResources().getDimensionPixelSize(h70.d.hyperion_button_large_with_icon_horizontal_padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Pair<Float, Float> peptasiaIconPosition() {
        return new Pair<>(Float.valueOf(((getLayout().getPrimaryHorizontal(0) + getPaddingLeft()) - this.peptasiaIconContext.getWidth()) - getPeptasiaIconRightPadding()), Float.valueOf((getPeptasiaPaint().getTextSize() / 2) + (getHeight() / 2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int peptasiaIconRightPadding_delegate$lambda$0(Context context) {
        return context.getResources().getDimensionPixelSize(h70.d.hyperion_button_peptasia_icon_right_padding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float peptasiaIconSize_delegate$lambda$0(Context context) {
        return context.getResources().getDimension(h70.d.hyperion_button_peptasia_icon_size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint peptasiaPaint_delegate$lambda$0(Context context, HyperionButton hyperionButton) {
        Paint paint = new Paint();
        paint.setTypeface(l4.h.h(context, h70.f.peptasia));
        paint.setTextSize(hyperionButton.getPeptasiaIconSize());
        return paint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorStateList primaryIconColors_delegate$lambda$0(Context context) {
        ColorStateList colorStateList = context.getResources().getColorStateList(h70.c.hyperion_button_primary_icon_color, context.getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        return colorStateList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorStateList secondaryIconColors_delegate$lambda$0(Context context) {
        ColorStateList colorStateList = context.getResources().getColorStateList(h70.c.white, context.getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void setButtonColors() {
        Pair pair = new Pair(Integer.valueOf(h70.c.white), Integer.valueOf(h70.e.hyperion_button_primary_bg_selector));
        Pair pair2 = new Pair(Integer.valueOf(h70.c.hyperion_button_secondary_text_color), Integer.valueOf(h70.e.hyperion_button_secondary_bg_selector));
        int i = e.$EnumSwitchMapping$0[getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    pair = i != 4 ? null : new Pair(Integer.valueOf(h70.c.white), Integer.valueOf(h70.e.hyperion_button_transactional_bg_selector));
                } else {
                    pair = new Pair(Integer.valueOf(h70.c.hyperion_button_tertiary_text_color), Integer.valueOf(h70.e.hyperion_button_tertiary_bg_selector));
                }
            } else if (!isPeptasiaStyleable()) {
                pair = pair2;
            }
        } else if (isPeptasiaStyleable()) {
            pair = pair2;
        }
        if (pair != null) {
            setTextColor(androidx.core.content.a.getColorStateList(getContext(), ((Number) pair.getFirst()).intValue()));
            if (((Number) pair.getSecond()).intValue() != 0) {
                setBackground(l4.h.f(getContext().getResources(), ((Number) pair.getSecond()).intValue(), getContext().getTheme()));
                if (getWidth() <= 0 || getHeight() <= 0) {
                    return;
                }
                updateButtonRadius();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCommonProperties() {
        setTypeface(l4.h.h(getContext(), h70.f.twdc_font_heavy));
        setGravity(17);
        setMaxLines(1);
        setAllCaps(false);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public static /* synthetic */ void setCustomColors$default(HyperionButton hyperionButton, HyperionColor hyperionColor, HyperionColor hyperionColor2, HyperionColor hyperionColor3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomColors");
        }
        if ((i & 4) != 0) {
            hyperionColor3 = null;
        }
        hyperionButton.setCustomColors(hyperionColor, hyperionColor2, hyperionColor3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPeptasiaIconInternal(String peptasiaIcon) {
        PeptasiaIconContext peptasiaIconContext;
        ColorStateList primaryIconColors;
        if (peptasiaIcon != null) {
            String strQ = isHexadecimal(peptasiaIcon) ? com.disney.wdpro.facility.flex.e0.q(getContext(), peptasiaIcon, h70.l.icon_guest_services) : com.disney.wdpro.facility.flex.e0.r(getContext(), peptasiaIcon, h70.l.icon_guest_services);
            Rect rect = new Rect();
            getPeptasiaPaint().getTextBounds(strQ, 0, strQ.length(), rect);
            int i = e.$EnumSwitchMapping$0[getType().ordinal()];
            if (i != 1) {
                primaryIconColors = i != 2 ? null : getSecondaryIconColors();
            } else {
                primaryIconColors = getPrimaryIconColors();
            }
            peptasiaIconContext = new PeptasiaIconContext(strQ, primaryIconColors, rect.width());
        } else {
            peptasiaIconContext = new PeptasiaIconContext(null, null, 0, 7, null);
        }
        this.peptasiaIconContext = peptasiaIconContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateButtonRadius() {
        Drawable background = getBackground();
        StateListDrawable stateListDrawable = background instanceof StateListDrawable ? (StateListDrawable) background : null;
        if (stateListDrawable != null) {
            stateListDrawable.setState(new int[]{R.attr.state_enabled, -16842919});
            Drawable current = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable = current instanceof GradientDrawable ? (GradientDrawable) current : null;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(getHeight() * 0.5f);
            }
            stateListDrawable.setState(new int[]{-16842910, -16842919});
            Drawable current2 = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable2 = current2 instanceof GradientDrawable ? (GradientDrawable) current2 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setCornerRadius(getHeight() * 0.5f);
            }
            stateListDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            Drawable current3 = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable3 = current3 instanceof GradientDrawable ? (GradientDrawable) current3 : null;
            if (gradientDrawable3 != null) {
                gradientDrawable3.setCornerRadius(getHeight() * 0.5f);
            }
            stateListDrawable.setState(isEnabled() ? new int[]{R.attr.state_enabled, -16842919} : new int[]{-16842910, -16842919});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateLargeButtonPadding() {
        if (this.size == a.LARGE) {
            Pair pair = isPeptasiaStyleable() ? new Pair(Integer.valueOf(getLargeButtonWithIconHorizontalPadding() + this.peptasiaIconContext.getWidth() + getPeptasiaIconRightPadding()), Integer.valueOf(getLargeButtonWithIconHorizontalPadding())) : new Pair(Integer.valueOf(getLargeButtonHorizontalPadding()), Integer.valueOf(getLargeButtonHorizontalPadding()));
            setPadding(((Number) pair.component1()).intValue(), getPaddingTop(), ((Number) pair.component2()).intValue(), getPaddingBottom());
        }
    }

    @NotNull
    protected final b getType() {
        b bVar = this.type;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("type");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        drawPeptasiaIcon(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || h <= 0) {
            return;
        }
        if (w == oldw && h == oldh) {
            return;
        }
        updateButtonRadius();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setButtonProperties(@NotNull CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        setCustomColors(new HyperionColor(com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDefaultBackgroundColorHex(), R.color.transparent), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getActiveBackgroundColorHex(), R.color.transparent), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDisabledBackgroundColorHex(), R.color.transparent)), new HyperionColor(com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDefaultColorHex(), h70.c.black), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getActiveColorHex(), h70.c.white), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDisabledColorHex(), h70.c.black)), new HyperionColor(com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDefaultBorderColorHex(), h70.c.black), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getActiveBorderColorHex(), h70.c.black), com.disney.wdpro.facility.flex.e0.b(getContext(), cta.getDisabledBorderColorHex(), h70.c.gray)));
        setEnabled(cta.getEnabled());
        setText(cta.getText().getText());
        setContentDescription(cta.getText().getAccessibilityText());
    }

    public final void setButtonType(@NotNull b buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        setType(buttonType);
        setButtonColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setButtonTypeWithPeptasiaIcon(@NotNull b buttonType, @Nullable String peptasiaIcon) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        setType(buttonType);
        setPeptasiaIconInternal(peptasiaIcon);
        updateLargeButtonPadding();
        setButtonColors();
        requestLayout();
    }

    @JvmOverloads
    public final void setCustomColors(@NotNull HyperionColor hyperionColor, @NotNull HyperionColor hyperionColor2) {
        Intrinsics.checkNotNullParameter(hyperionColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(hyperionColor2, "textColor");
        setCustomColors$default(this, hyperionColor, hyperionColor2, null, 4, null);
    }

    protected final void setType(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.type = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setCustomColors(@NotNull HyperionColor backgroundColor, @NotNull HyperionColor textColor, @Nullable HyperionColor strokeColor) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {-16842910};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(backgroundColor.getDisabled());
        if (strokeColor != null) {
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(h70.d.hyperion_button_stroke_width), strokeColor.getDisabled());
        }
        Unit unit = Unit.INSTANCE;
        stateListDrawable.addState(iArr, gradientDrawable);
        int[] iArr2 = {R.attr.state_pressed};
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(backgroundColor.getActive());
        if (strokeColor != null) {
            gradientDrawable2.setStroke(getResources().getDimensionPixelSize(h70.d.hyperion_button_stroke_width), strokeColor.getActive());
        }
        stateListDrawable.addState(iArr2, gradientDrawable2);
        int[] iArr3 = new int[0];
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(backgroundColor.getDefault());
        if (strokeColor != null) {
            gradientDrawable3.setStroke(getResources().getDimensionPixelSize(h70.d.hyperion_button_stroke_width), strokeColor.getDefault());
        }
        stateListDrawable.addState(iArr3, gradientDrawable3);
        int[][] iArr4 = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_enabled}};
        int[] iArr5 = {textColor.getDisabled(), textColor.getActive(), textColor.getDefault()};
        setBackground(stateListDrawable);
        updateButtonRadius();
        setTextColor(new ColorStateList(iArr4, iArr5));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.HyperionButton$d, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$d;", "", "", CBSpecialEventsConstants.ICON, "Landroid/content/res/ColorStateList;", "color", "", "width", "<init>", "(Ljava/lang/String;Landroid/content/res/ColorStateList;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Landroid/content/res/ColorStateList;", "a", "()Landroid/content/res/ColorStateList;", "I", "c", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PeptasiaIconContext {
        public static final int $stable = 8;

        @Nullable
        private final ColorStateList color;

        @Nullable
        private final String icon;
        private final int width;

        public PeptasiaIconContext(@Nullable String str, @Nullable ColorStateList colorStateList, int i) {
            this.icon = str;
            this.color = colorStateList;
            this.width = i;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStateList getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PeptasiaIconContext)) {
                return false;
            }
            PeptasiaIconContext peptasiaIconContext = (PeptasiaIconContext) other;
            return Intrinsics.areEqual(this.icon, peptasiaIconContext.icon) && Intrinsics.areEqual(this.color, peptasiaIconContext.color) && this.width == peptasiaIconContext.width;
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ColorStateList colorStateList = this.color;
            return ((iHashCode + (colorStateList != null ? colorStateList.hashCode() : 0)) * 31) + Integer.hashCode(this.width);
        }

        @NotNull
        public String toString() {
            return "PeptasiaIconContext(icon=" + this.icon + ", color=" + this.color + ", width=" + this.width + ")";
        }

        public /* synthetic */ PeptasiaIconContext(String str, ColorStateList colorStateList, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : colorStateList, (i2 & 4) != 0 ? 0 : i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
