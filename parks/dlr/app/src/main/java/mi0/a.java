package mi0;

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
import com.squareup.moshi.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lmi0/a;", "", "<init>", "()V", "Lcom/squareup/moshi/v;", "b", "Lcom/squareup/moshi/v;", "baseInstance", "c", "a", "()Lcom/squareup/moshi/v;", "instance", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInAppMoshi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n+ 2 MoshiExt.kt\ncom/salesforce/android/smi/remote/internal/adapters/MoshiExtKt\n*L\n1#1,74:1\n11#2,3:75\n30#2:78\n14#2:79\n11#2,3:80\n30#2:83\n14#2:84\n11#2,3:85\n30#2:88\n14#2:89\n11#2,3:90\n30#2:93\n14#2:94\n11#2,3:95\n30#2:98\n14#2:99\n11#2,3:100\n30#2:103\n14#2:104\n11#2,3:105\n30#2:108\n14#2:109\n11#2,3:110\n30#2:113\n14#2:114\n11#2,3:115\n30#2:118\n14#2:119\n11#2,3:120\n30#2:123\n14#2:124\n11#2,3:125\n30#2:128\n14#2:129\n*S KotlinDebug\n*F\n+ 1 InAppMoshi.kt\ncom/salesforce/android/smi/remote/internal/adapters/InAppMoshi\n*L\n44#1:75,3\n44#1:78\n44#1:79\n45#1:80,3\n45#1:83\n45#1:84\n46#1:85,3\n46#1:88\n46#1:89\n47#1:90,3\n47#1:93\n47#1:94\n48#1:95,3\n48#1:98\n48#1:99\n49#1:100,3\n49#1:103\n49#1:104\n50#1:105,3\n50#1:108\n50#1:109\n51#1:110,3\n51#1:113\n51#1:114\n52#1:115,3\n52#1:118\n52#1:119\n53#1:120,3\n53#1:123\n53#1:124\n54#1:125,3\n54#1:128\n54#1:129\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final v baseInstance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final v instance;

    static {
        c cVar = new c();
        v.b bVarA = new v.b().a(cVar.h()).a(cVar.r()).a(cVar.x()).a(cVar.c()).a(cVar.d()).a(cVar.i()).a(cVar.t()).a(cVar.A()).a(cVar.u()).a(cVar.k()).a(cVar.l()).a(cVar.p()).a(cVar.o()).a(cVar.q()).a(cVar.n()).a(cVar.m()).a(cVar.j()).a(cVar.v()).a(cVar.y()).a(cVar.z()).a(cVar.b());
        Intrinsics.checkNotNullExpressionValue(bVarA, "add(...)");
        ProgressIndicatorType progressIndicatorType = ProgressIndicatorType.ProgressUpdateIndicator;
        lk0.a aVarA = lk0.a.a(ProgressIndicatorType.class);
        if (progressIndicatorType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.progressIndicators.ProgressIndicatorType");
        }
        lk0.a aVarD = aVarA.d(progressIndicatorType);
        Intrinsics.checkNotNullExpressionValue(aVarD, "withUnknownFallback(...)");
        v.b bVarC = bVarA.c(ProgressIndicatorType.class, aVarD);
        Intrinsics.checkNotNullExpressionValue(bVarC, "add(...)");
        ParticipantRoleType participantRoleType = ParticipantRoleType.Unknown;
        lk0.a aVarA2 = lk0.a.a(ParticipantRoleType.class);
        if (participantRoleType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType");
        }
        lk0.a aVarD2 = aVarA2.d(participantRoleType);
        Intrinsics.checkNotNullExpressionValue(aVarD2, "withUnknownFallback(...)");
        v.b bVarC2 = bVarC.c(ParticipantRoleType.class, aVarD2);
        Intrinsics.checkNotNullExpressionValue(bVarC2, "add(...)");
        ConversationEntryType conversationEntryType = ConversationEntryType.UnknownEntry;
        lk0.a aVarA3 = lk0.a.a(ConversationEntryType.class);
        if (conversationEntryType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType");
        }
        lk0.a aVarD3 = aVarA3.d(conversationEntryType);
        Intrinsics.checkNotNullExpressionValue(aVarD3, "withUnknownFallback(...)");
        v.b bVarC3 = bVarC2.c(ConversationEntryType.class, aVarD3);
        Intrinsics.checkNotNullExpressionValue(bVarC3, "add(...)");
        PreChatFieldType preChatFieldType = PreChatFieldType.Text;
        lk0.a aVarA4 = lk0.a.a(PreChatFieldType.class);
        if (preChatFieldType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType");
        }
        lk0.a aVarD4 = aVarA4.d(preChatFieldType);
        Intrinsics.checkNotNullExpressionValue(aVarD4, "withUnknownFallback(...)");
        v.b bVarC4 = bVarC3.c(PreChatFieldType.class, aVarD4);
        Intrinsics.checkNotNullExpressionValue(bVarC4, "add(...)");
        DeploymentType deploymentType = DeploymentType.Mobile;
        lk0.a aVarA5 = lk0.a.a(DeploymentType.class);
        if (deploymentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.DeploymentType");
        }
        lk0.a aVarD5 = aVarA5.d(deploymentType);
        Intrinsics.checkNotNullExpressionValue(aVarD5, "withUnknownFallback(...)");
        v.b bVarC5 = bVarC4.c(DeploymentType.class, aVarD5);
        Intrinsics.checkNotNullExpressionValue(bVarC5, "add(...)");
        ParticipantChangedOperation participantChangedOperation = ParticipantChangedOperation.Unknown;
        lk0.a aVarA6 = lk0.a.a(ParticipantChangedOperation.class);
        if (participantChangedOperation == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation");
        }
        lk0.a aVarD6 = aVarA6.d(participantChangedOperation);
        Intrinsics.checkNotNullExpressionValue(aVarD6, "withUnknownFallback(...)");
        v.b bVarC6 = bVarC5.c(ParticipantChangedOperation.class, aVarD6);
        Intrinsics.checkNotNullExpressionValue(bVarC6, "add(...)");
        RoutingType routingType = RoutingType.Unknown;
        lk0.a aVarA7 = lk0.a.a(RoutingType.class);
        if (routingType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType");
        }
        lk0.a aVarD7 = aVarA7.d(routingType);
        Intrinsics.checkNotNullExpressionValue(aVarD7, "withUnknownFallback(...)");
        v.b bVarC7 = bVarC6.c(RoutingType.class, aVarD7);
        Intrinsics.checkNotNullExpressionValue(bVarC7, "add(...)");
        RoutingWorkType routingWorkType = RoutingWorkType.Unknown;
        lk0.a aVarA8 = lk0.a.a(RoutingWorkType.class);
        if (routingWorkType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType");
        }
        lk0.a aVarD8 = aVarA8.d(routingWorkType);
        Intrinsics.checkNotNullExpressionValue(aVarD8, "withUnknownFallback(...)");
        v.b bVarC8 = bVarC7.c(RoutingWorkType.class, aVarD8);
        Intrinsics.checkNotNullExpressionValue(bVarC8, "add(...)");
        RoutingFailureType routingFailureType = RoutingFailureType.Unknown;
        lk0.a aVarA9 = lk0.a.a(RoutingFailureType.class);
        if (routingFailureType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType");
        }
        lk0.a aVarD9 = aVarA9.d(routingFailureType);
        Intrinsics.checkNotNullExpressionValue(aVarD9, "withUnknownFallback(...)");
        v.b bVarC9 = bVarC8.c(RoutingFailureType.class, aVarD9);
        Intrinsics.checkNotNullExpressionValue(bVarC9, "add(...)");
        FormType formType = FormType.PreChat;
        lk0.a aVarA10 = lk0.a.a(FormType.class);
        if (formType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.internal.dto.response.remoteconfig.FormType");
        }
        lk0.a aVarD10 = aVarA10.d(formType);
        Intrinsics.checkNotNullExpressionValue(aVarD10, "withUnknownFallback(...)");
        v.b bVarC10 = bVarC9.c(FormType.class, aVarD10);
        Intrinsics.checkNotNullExpressionValue(bVarC10, "add(...)");
        AttachmentType attachmentType = AttachmentType.Unknown;
        lk0.a aVarA11 = lk0.a.a(AttachmentType.class);
        if (attachmentType == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType");
        }
        lk0.a aVarD11 = aVarA11.d(attachmentType);
        Intrinsics.checkNotNullExpressionValue(aVarD11, "withUnknownFallback(...)");
        v.b bVarC11 = bVarC10.c(AttachmentType.class, aVarD11);
        Intrinsics.checkNotNullExpressionValue(bVarC11, "add(...)");
        v vVarE = bVarC11.b(new UUIDAdapter()).b(new URIAdapter()).b(new MessageTimestampsAdapter()).d(new nk0.b()).e();
        Intrinsics.checkNotNullExpressionValue(vVarE, "let(...)");
        baseInstance = vVarE;
        c cVar2 = new c();
        v vVarE2 = vVarE.i().a(cVar2.f(vVarE)).a(cVar2.e(vVarE)).a(cVar2.w(vVarE)).a(cVar2.a(vVarE)).a(cVar2.g(vVarE)).a(cVar2.s(vVarE)).a(cVar2.B(vVarE)).e();
        Intrinsics.checkNotNullExpressionValue(vVarE2, "let(...)");
        instance = vVarE2;
    }

    private a() {
    }

    @NotNull
    public final v a() {
        return instance;
    }
}
