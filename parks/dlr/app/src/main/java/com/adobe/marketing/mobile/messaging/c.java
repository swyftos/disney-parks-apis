package com.adobe.marketing.mobile.messaging;

import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/c;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/messaging/e;", "contentCardSchemaData", "", "d", "(Lcom/adobe/marketing/mobile/messaging/e;)V", "", "propositionId", "c", "(Ljava/lang/String;)V", "", "a", "Ljava/util/Map;", "contentCardSchemaDataMap", "b", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @NotNull
    private static final Lazy<c> d = LazyKt.lazy(a.l);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, e> contentCardSchemaDataMap;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/c;", "f", "()Lcom/adobe/marketing/mobile/messaging/c;"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function0<c> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c(null);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.c$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/c$b;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/messaging/c;", "instance$delegate", "Lkotlin/Lazy;", "a", "()Lcom/adobe/marketing/mobile/messaging/c;", "getInstance$annotations", "instance", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a() {
            return (c) c.d.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static final c b() {
        return INSTANCE.a();
    }

    @JvmName(name = "removeContentCardSchemaData")
    public final void c(@NotNull String propositionId) {
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        this.contentCardSchemaDataMap.remove(propositionId);
    }

    @JvmName(name = "storeContentCardSchemaData")
    public final void d(@NotNull e contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "contentCardSchemaData");
        j0 j0Var = contentCardSchemaData.a;
        if (j0Var.d == null) {
            return;
        }
        Map<String, e> map = this.contentCardSchemaDataMap;
        String strH = j0Var.j().h();
        Intrinsics.checkNotNullExpressionValue(strH, "contentCardSchemaData.parent.proposition.uniqueId");
        map.put(strH, contentCardSchemaData);
    }

    private c() {
        this.contentCardSchemaDataMap = new HashMap();
    }
}
