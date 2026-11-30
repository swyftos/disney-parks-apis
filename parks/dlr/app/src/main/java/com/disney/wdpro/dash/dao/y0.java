package com.disney.wdpro.dash.dao;

import com.disney.wdpro.facility.dto.SingleVideoModuleDTO;
import com.disney.wdpro.facility.model.SingleVideoItem;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dash/dao/y0;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/disney/wdpro/facility/model/SingleVideoItem;", "<init>", "()V", "Lcom/disney/wdpro/facility/dto/SingleVideoModuleDTO;", "input", "b", "(Lcom/disney/wdpro/facility/dto/SingleVideoModuleDTO;)Lcom/disney/wdpro/facility/model/SingleVideoItem;", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "a", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/disney/wdpro/facility/model/SingleVideoItem;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMobileNetworkDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMobileNetworkDAO.kt\ncom/disney/wdpro/dash/dao/SingleVideoDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1193#2,2:149\n1267#2,4:151\n1193#2,2:155\n1267#2,4:157\n*S KotlinDebug\n*F\n+ 1 CBMobileNetworkDAO.kt\ncom/disney/wdpro/dash/dao/SingleVideoDeserializer\n*L\n120#1:149,2\n120#1:151,4\n124#1:155,2\n124#1:157,4\n*E\n"})
public final class y0 extends JsonDeserializer<SingleVideoItem> {

    @NotNull
    private static final String MULTI_SINGLE_VIDEO_MODULE_CARD_GIF = "cardGif";

    @NotNull
    private static final String MULTI_SINGLE_VIDEO_MODULE_CARD_IMAGE = "cardImage";

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final com.disney.wdpro.facility.model.SingleVideoItem b(com.disney.wdpro.facility.dto.SingleVideoModuleDTO r25) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.dash.dao.y0.b(com.disney.wdpro.facility.dto.SingleVideoModuleDTO):com.disney.wdpro.facility.model.SingleVideoItem");
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SingleVideoItem deserialize(@NotNull JsonParser p, @Nullable DeserializationContext ctxt) {
        Intrinsics.checkNotNullParameter(p, "p");
        SingleVideoModuleDTO singleVideoModuleDTO = (SingleVideoModuleDTO) p.readValueAs(SingleVideoModuleDTO.class);
        Intrinsics.checkNotNull(singleVideoModuleDTO);
        return b(singleVideoModuleDTO);
    }
}
