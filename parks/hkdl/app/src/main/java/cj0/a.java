package cj0;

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
import com.squareup.moshi.adapters.EnumJsonAdapter;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcj0/a;", "", "<init>", "()V", "Lcom/squareup/moshi/q;", "b", "Lcom/squareup/moshi/q;", "baseInstance", "c", "a", "()Lcom/squareup/moshi/q;", "instance", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMoshi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n+ 2 MoshiExt.kt\ncom/salesforce/android/smi/remote/internal/adapters/MoshiExtKt\n*L\n1#1,74:1\n11#2,3:75\n30#2:78\n14#2:79\n11#2,3:80\n30#2:83\n14#2:84\n11#2,3:85\n30#2:88\n14#2:89\n11#2,3:90\n30#2:93\n14#2:94\n11#2,3:95\n30#2:98\n14#2:99\n11#2,3:100\n30#2:103\n14#2:104\n11#2,3:105\n30#2:108\n14#2:109\n11#2,3:110\n30#2:113\n14#2:114\n11#2,3:115\n30#2:118\n14#2:119\n11#2,3:120\n30#2:123\n14#2:124\n11#2,3:125\n30#2:128\n14#2:129\n*S KotlinDebug\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n*L\n44#1:75,3\n44#1:78\n44#1:79\n45#1:80,3\n45#1:83\n45#1:84\n46#1:85,3\n46#1:88\n46#1:89\n47#1:90,3\n47#1:93\n47#1:94\n48#1:95,3\n48#1:98\n48#1:99\n49#1:100,3\n49#1:103\n49#1:104\n50#1:105,3\n50#1:108\n50#1:109\n51#1:110,3\n51#1:113\n51#1:114\n52#1:115,3\n52#1:118\n52#1:119\n53#1:120,3\n53#1:123\n53#1:124\n54#1:125,3\n54#1:128\n54#1:129\n*E\n"})
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final q baseInstance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final q instance;

    static {
        c cVar = new c();
        q.b bVarA = new q.b().a(cVar.h()).a(cVar.r()).a(cVar.x()).a(cVar.c()).a(cVar.d()).a(cVar.i()).a(cVar.t()).a(cVar.A()).a(cVar.u()).a(cVar.k()).a(cVar.l()).a(cVar.p()).a(cVar.o()).a(cVar.q()).a(cVar.n()).a(cVar.m()).a(cVar.j()).a(cVar.v()).a(cVar.y()).a(cVar.z()).a(cVar.b());
        Intrinsics.checkNotNullExpressionValue(bVarA, "add(...)");
        ProgressIndicatorType progressIndicatorType = ProgressIndicatorType.ProgressUpdateIndicator;
        EnumJsonAdapter enumJsonAdapterCreate = EnumJsonAdapter.create(ProgressIndicatorType.class);
        if (progressIndicatorType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicatorType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback = enumJsonAdapterCreate.withUnknownFallback(progressIndicatorType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback, "withUnknownFallback(...)");
        q.b bVarC = bVarA.c(ProgressIndicatorType.class, enumJsonAdapterWithUnknownFallback);
        Intrinsics.checkNotNullExpressionValue(bVarC, "add(...)");
        ParticipantRoleType participantRoleType = ParticipantRoleType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate2 = EnumJsonAdapter.create(ParticipantRoleType.class);
        if (participantRoleType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback2 = enumJsonAdapterCreate2.withUnknownFallback(participantRoleType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback2, "withUnknownFallback(...)");
        q.b bVarC2 = bVarC.c(ParticipantRoleType.class, enumJsonAdapterWithUnknownFallback2);
        Intrinsics.checkNotNullExpressionValue(bVarC2, "add(...)");
        ConversationEntryType conversationEntryType = ConversationEntryType.UnknownEntry;
        EnumJsonAdapter enumJsonAdapterCreate3 = EnumJsonAdapter.create(ConversationEntryType.class);
        if (conversationEntryType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback3 = enumJsonAdapterCreate3.withUnknownFallback(conversationEntryType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback3, "withUnknownFallback(...)");
        q.b bVarC3 = bVarC2.c(ConversationEntryType.class, enumJsonAdapterWithUnknownFallback3);
        Intrinsics.checkNotNullExpressionValue(bVarC3, "add(...)");
        PreChatFieldType preChatFieldType = PreChatFieldType.Text;
        EnumJsonAdapter enumJsonAdapterCreate4 = EnumJsonAdapter.create(PreChatFieldType.class);
        if (preChatFieldType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback4 = enumJsonAdapterCreate4.withUnknownFallback(preChatFieldType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback4, "withUnknownFallback(...)");
        q.b bVarC4 = bVarC3.c(PreChatFieldType.class, enumJsonAdapterWithUnknownFallback4);
        Intrinsics.checkNotNullExpressionValue(bVarC4, "add(...)");
        DeploymentType deploymentType = DeploymentType.Mobile;
        EnumJsonAdapter enumJsonAdapterCreate5 = EnumJsonAdapter.create(DeploymentType.class);
        if (deploymentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.DeploymentType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback5 = enumJsonAdapterCreate5.withUnknownFallback(deploymentType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback5, "withUnknownFallback(...)");
        q.b bVarC5 = bVarC4.c(DeploymentType.class, enumJsonAdapterWithUnknownFallback5);
        Intrinsics.checkNotNullExpressionValue(bVarC5, "add(...)");
        ParticipantChangedOperation participantChangedOperation = ParticipantChangedOperation.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate6 = EnumJsonAdapter.create(ParticipantChangedOperation.class);
        if (participantChangedOperation == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback6 = enumJsonAdapterCreate6.withUnknownFallback(participantChangedOperation);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback6, "withUnknownFallback(...)");
        q.b bVarC6 = bVarC5.c(ParticipantChangedOperation.class, enumJsonAdapterWithUnknownFallback6);
        Intrinsics.checkNotNullExpressionValue(bVarC6, "add(...)");
        RoutingType routingType = RoutingType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate7 = EnumJsonAdapter.create(RoutingType.class);
        if (routingType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback7 = enumJsonAdapterCreate7.withUnknownFallback(routingType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback7, "withUnknownFallback(...)");
        q.b bVarC7 = bVarC6.c(RoutingType.class, enumJsonAdapterWithUnknownFallback7);
        Intrinsics.checkNotNullExpressionValue(bVarC7, "add(...)");
        RoutingWorkType routingWorkType = RoutingWorkType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate8 = EnumJsonAdapter.create(RoutingWorkType.class);
        if (routingWorkType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback8 = enumJsonAdapterCreate8.withUnknownFallback(routingWorkType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback8, "withUnknownFallback(...)");
        q.b bVarC8 = bVarC7.c(RoutingWorkType.class, enumJsonAdapterWithUnknownFallback8);
        Intrinsics.checkNotNullExpressionValue(bVarC8, "add(...)");
        RoutingFailureType routingFailureType = RoutingFailureType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate9 = EnumJsonAdapter.create(RoutingFailureType.class);
        if (routingFailureType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback9 = enumJsonAdapterCreate9.withUnknownFallback(routingFailureType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback9, "withUnknownFallback(...)");
        q.b bVarC9 = bVarC8.c(RoutingFailureType.class, enumJsonAdapterWithUnknownFallback9);
        Intrinsics.checkNotNullExpressionValue(bVarC9, "add(...)");
        FormType formType = FormType.PreChat;
        EnumJsonAdapter enumJsonAdapterCreate10 = EnumJsonAdapter.create(FormType.class);
        if (formType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FormType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback10 = enumJsonAdapterCreate10.withUnknownFallback(formType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback10, "withUnknownFallback(...)");
        q.b bVarC10 = bVarC9.c(FormType.class, enumJsonAdapterWithUnknownFallback10);
        Intrinsics.checkNotNullExpressionValue(bVarC10, "add(...)");
        AttachmentType attachmentType = AttachmentType.Unknown;
        EnumJsonAdapter enumJsonAdapterCreate11 = EnumJsonAdapter.create(AttachmentType.class);
        if (attachmentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType");
        }
        EnumJsonAdapter enumJsonAdapterWithUnknownFallback11 = enumJsonAdapterCreate11.withUnknownFallback(attachmentType);
        Intrinsics.checkNotNullExpressionValue(enumJsonAdapterWithUnknownFallback11, "withUnknownFallback(...)");
        q.b bVarC11 = bVarC10.c(AttachmentType.class, enumJsonAdapterWithUnknownFallback11);
        Intrinsics.checkNotNullExpressionValue(bVarC11, "add(...)");
        q qVarE = bVarC11.b(new UUIDAdapter()).b(new URIAdapter()).b(new MessageTimestampsAdapter()).d(new com.squareup.moshi.kotlin.reflect.a()).e();
        Intrinsics.checkNotNullExpressionValue(qVarE, "let(...)");
        baseInstance = qVarE;
        c cVar2 = new c();
        q qVarE2 = qVarE.i().a(cVar2.f(qVarE)).a(cVar2.e(qVarE)).a(cVar2.w(qVarE)).a(cVar2.a(qVarE)).a(cVar2.g(qVarE)).a(cVar2.s(qVarE)).a(cVar2.B(qVarE)).e();
        Intrinsics.checkNotNullExpressionValue(qVarE2, "let(...)");
        instance = qVarE2;
    }

    private a() {
    }

    public final q a() {
        return instance;
    }
}
