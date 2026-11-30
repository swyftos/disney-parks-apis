package fk0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicatorType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.DeploymentType;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FormType;
import com.salesforce.android.smi.remote.internal.adapters.MessageTimestampsAdapter;
import com.salesforce.android.smi.remote.internal.adapters.URIAdapter;
import com.salesforce.android.smi.remote.internal.adapters.UUIDAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.adapters.EnumJsonAdapter;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lfk0/a;", "", "<init>", "()V", "Lcom/squareup/moshi/Moshi;", "b", "Lcom/squareup/moshi/Moshi;", "baseInstance", "c", "a", "()Lcom/squareup/moshi/Moshi;", "instance", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMoshi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n+ 2 MoshiExt.kt\ncom/salesforce/android/smi/remote/internal/adapters/MoshiExtKt\n*L\n1#1,74:1\n11#2,3:75\n30#2:78\n14#2:79\n11#2,3:80\n30#2:83\n14#2:84\n11#2,3:85\n30#2:88\n14#2:89\n11#2,3:90\n30#2:93\n14#2:94\n11#2,3:95\n30#2:98\n14#2:99\n11#2,3:100\n30#2:103\n14#2:104\n11#2,3:105\n30#2:108\n14#2:109\n11#2,3:110\n30#2:113\n14#2:114\n11#2,3:115\n30#2:118\n14#2:119\n11#2,3:120\n30#2:123\n14#2:124\n11#2,3:125\n30#2:128\n14#2:129\n*S KotlinDebug\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n*L\n44#1:75,3\n44#1:78\n44#1:79\n45#1:80,3\n45#1:83\n45#1:84\n46#1:85,3\n46#1:88\n46#1:89\n47#1:90,3\n47#1:93\n47#1:94\n48#1:95,3\n48#1:98\n48#1:99\n49#1:100,3\n49#1:103\n49#1:104\n50#1:105,3\n50#1:108\n50#1:109\n51#1:110,3\n51#1:113\n51#1:114\n52#1:115,3\n52#1:118\n52#1:119\n53#1:120,3\n53#1:123\n53#1:124\n54#1:125,3\n54#1:128\n54#1:129\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Moshi baseInstance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Moshi instance;

    static {
        c cVar = new c();
        Moshi.Builder builderAdd = new Moshi.Builder().add(cVar.h()).add(cVar.r()).add(cVar.x()).add(cVar.c()).add(cVar.d()).add(cVar.i()).add(cVar.t()).add(cVar.A()).add(cVar.u()).add(cVar.k()).add(cVar.l()).add(cVar.p()).add(cVar.o()).add(cVar.q()).add(cVar.n()).add(cVar.m()).add(cVar.j()).add(cVar.v()).add(cVar.y()).add(cVar.z()).add(cVar.b());
        Intrinsics.checkNotNullExpressionValue(builderAdd, "add(...)");
        ProgressIndicatorType progressIndicatorType = ProgressIndicatorType.ProgressUpdateIndicator;
        EnumJsonAdapter enumJsonAdapterCreate = EnumJsonAdapter.create(ProgressIndicatorType.class);
        if (progressIndicatorType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicatorType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback = enumJsonAdapterCreate.withUnknownFallback(progressIndicatorType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback, "withUnknownFallback(...)");
        Moshi.Builder builderAdd2 = builderAdd.add(ProgressIndicatorType.class, enumJsonAdapterWithUnknownFallback);
        Intrinsics.checkNotNullExpressionValue(builderAdd2, "add(...)");
        ParticipantRoleType participantRoleType = ParticipantRoleType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate2 = EnumJsonAdapter.create(ParticipantRoleType.class);
        if (participantRoleType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback2 = enumJsonAdapterCreate2.withUnknownFallback(participantRoleType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback2, "withUnknownFallback(...)");
        Moshi.Builder builderAdd3 = builderAdd2.add(ParticipantRoleType.class, enumJsonAdapterWithUnknownFallback2);
        Intrinsics.checkNotNullExpressionValue(builderAdd3, "add(...)");
        ConversationEntryType conversationEntryType = ConversationEntryType.UnknownEntry;
        EnumJsonAdapter enumJsonAdapterCreate3 = EnumJsonAdapter.create(ConversationEntryType.class);
        if (conversationEntryType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback3 = enumJsonAdapterCreate3.withUnknownFallback(conversationEntryType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback3, "withUnknownFallback(...)");
        Moshi.Builder builderAdd4 = builderAdd3.add(ConversationEntryType.class, enumJsonAdapterWithUnknownFallback3);
        Intrinsics.checkNotNullExpressionValue(builderAdd4, "add(...)");
        PreChatFieldType preChatFieldType = PreChatFieldType.Text;
        EnumJsonAdapter enumJsonAdapterCreate4 = EnumJsonAdapter.create(PreChatFieldType.class);
        if (preChatFieldType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback4 = enumJsonAdapterCreate4.withUnknownFallback(preChatFieldType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback4, "withUnknownFallback(...)");
        Moshi.Builder builderAdd5 = builderAdd4.add(PreChatFieldType.class, enumJsonAdapterWithUnknownFallback4);
        Intrinsics.checkNotNullExpressionValue(builderAdd5, "add(...)");
        DeploymentType deploymentType = DeploymentType.Mobile;
        EnumJsonAdapter enumJsonAdapterCreate5 = EnumJsonAdapter.create(DeploymentType.class);
        if (deploymentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.DeploymentType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback5 = enumJsonAdapterCreate5.withUnknownFallback(deploymentType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback5, "withUnknownFallback(...)");
        Moshi.Builder builderAdd6 = builderAdd5.add(DeploymentType.class, enumJsonAdapterWithUnknownFallback5);
        Intrinsics.checkNotNullExpressionValue(builderAdd6, "add(...)");
        ParticipantChangedOperation participantChangedOperation = ParticipantChangedOperation.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate6 = EnumJsonAdapter.create(ParticipantChangedOperation.class);
        if (participantChangedOperation == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback6 = enumJsonAdapterCreate6.withUnknownFallback(participantChangedOperation);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback6, "withUnknownFallback(...)");
        Moshi.Builder builderAdd7 = builderAdd6.add(ParticipantChangedOperation.class, enumJsonAdapterWithUnknownFallback6);
        Intrinsics.checkNotNullExpressionValue(builderAdd7, "add(...)");
        RoutingType routingType = RoutingType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate7 = EnumJsonAdapter.create(RoutingType.class);
        if (routingType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback7 = enumJsonAdapterCreate7.withUnknownFallback(routingType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback7, "withUnknownFallback(...)");
        Moshi.Builder builderAdd8 = builderAdd7.add(RoutingType.class, enumJsonAdapterWithUnknownFallback7);
        Intrinsics.checkNotNullExpressionValue(builderAdd8, "add(...)");
        RoutingWorkType routingWorkType = RoutingWorkType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate8 = EnumJsonAdapter.create(RoutingWorkType.class);
        if (routingWorkType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback8 = enumJsonAdapterCreate8.withUnknownFallback(routingWorkType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback8, "withUnknownFallback(...)");
        Moshi.Builder builderAdd9 = builderAdd8.add(RoutingWorkType.class, enumJsonAdapterWithUnknownFallback8);
        Intrinsics.checkNotNullExpressionValue(builderAdd9, "add(...)");
        RoutingFailureType routingFailureType = RoutingFailureType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate9 = EnumJsonAdapter.create(RoutingFailureType.class);
        if (routingFailureType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback9 = enumJsonAdapterCreate9.withUnknownFallback(routingFailureType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback9, "withUnknownFallback(...)");
        Moshi.Builder builderAdd10 = builderAdd9.add(RoutingFailureType.class, enumJsonAdapterWithUnknownFallback9);
        Intrinsics.checkNotNullExpressionValue(builderAdd10, "add(...)");
        FormType formType = FormType.PreChat;
        EnumJsonAdapter enumJsonAdapterCreate10 = EnumJsonAdapter.create(FormType.class);
        if (formType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FormType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback10 = enumJsonAdapterCreate10.withUnknownFallback(formType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback10, "withUnknownFallback(...)");
        Moshi.Builder builderAdd11 = builderAdd10.add(FormType.class, enumJsonAdapterWithUnknownFallback10);
        Intrinsics.checkNotNullExpressionValue(builderAdd11, "add(...)");
        AttachmentType attachmentType = AttachmentType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate11 = EnumJsonAdapter.create(AttachmentType.class);
        if (attachmentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback11 = enumJsonAdapterCreate11.withUnknownFallback(attachmentType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback11, "withUnknownFallback(...)");
        Moshi.Builder builderAdd12 = builderAdd11.add(AttachmentType.class, enumJsonAdapterWithUnknownFallback11);
        Intrinsics.checkNotNullExpressionValue(builderAdd12, "add(...)");
        Moshi moshiBuild = builderAdd12.add(new UUIDAdapter()).add(new URIAdapter()).add(new MessageTimestampsAdapter()).addLast(new KotlinJsonAdapterFactory()).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "let(...)");
        baseInstance = moshiBuild;
        c cVar2 = new c();
        Moshi moshiBuild2 = moshiBuild.newBuilder().add(cVar2.f(moshiBuild)).add(cVar2.e(moshiBuild)).add(cVar2.w(moshiBuild)).add(cVar2.a(moshiBuild)).add(cVar2.g(moshiBuild)).add(cVar2.s(moshiBuild)).add(cVar2.B(moshiBuild)).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild2, "let(...)");
        instance = moshiBuild2;
    }

    private a() {
    }

    @NotNull
    public final Moshi a() {
        return instance;
    }
}
