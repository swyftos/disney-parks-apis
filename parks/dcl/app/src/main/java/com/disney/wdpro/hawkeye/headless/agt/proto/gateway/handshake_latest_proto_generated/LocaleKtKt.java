package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: compiled from: LocaleKt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Locale;", BlockContactsIQ.ELEMENT, "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/LocaleKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializelocale", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class LocaleKtKt {
    @JvmName(name = "-initializelocale")
    /* JADX INFO: renamed from: -initializelocale, reason: not valid java name */
    public static final System.Locale m3517initializelocale(Function1<? super LocaleKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LocaleKt.Dsl.Companion companion = LocaleKt.Dsl.INSTANCE;
        System.Locale.Builder builderNewBuilder = System.Locale.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        LocaleKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ System.Locale copy(System.Locale locale, Function1<? super LocaleKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(locale, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LocaleKt.Dsl.Companion companion = LocaleKt.Dsl.INSTANCE;
        System.Locale.Builder builder = locale.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        LocaleKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
