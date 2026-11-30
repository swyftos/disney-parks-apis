package com.disney.wdpro.ma.jetpack.compose.composable.error_banner.preview;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import u3.j;
import w3.a;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/preview/MAErrorBannerDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerDataProvider.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/preview/MAErrorBannerDataProvider\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,131:1\n113#2:132\n113#2:133\n113#2:134\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerDataProvider.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/preview/MAErrorBannerDataProvider\n*L\n49#1:132\n79#1:133\n110#1:134\n*E\n"})
public final class MAErrorBannerDataProvider implements a<MABannerConfig> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<MABannerConfig> values;

    public MAErrorBannerDataProvider() {
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null);
        j.a aVar = j.b;
        int iF = aVar.f();
        MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        MABannerConfig.BannerMessage bannerMessage = new MABannerConfig.BannerMessage(null, new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null), new Visibility(true), false, null, 25, null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
        int iF2 = aVar.f();
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        float f = 4;
        this.values = SequencesKt.sequenceOf(new MABannerConfig[]{bannerMessage, new MABannerConfig.BannerMessage(new MATextStyleConfig(textWithAccessibility2, iF2, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, h.h(f), 0.0f, 0.0f, 13, null), null), new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null), new Visibility(true), false, null, 24, null), new MABannerConfig.BannerMessageWithCloseORRetry(new MATextStyleConfig(new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, h.h(f), 0.0f, 0.0f, 13, null), null), new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null), new Visibility(true), false, new Function0() { // from class: fz.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, null, null, 104, null), new MABannerConfig.BannerMessageWithCloseORRetry(new MATextStyleConfig(new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight2, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, h.h(f), 0.0f, 0.0f, 13, null), null), new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null), new Visibility(true), false, new Function0() { // from class: fz.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: fz.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, null, 72, null)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MABannerConfig> getValues() {
        return this.values;
    }
}
