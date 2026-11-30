package com.disney.wdpro.friendsservices.model.dto;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SharePhotoPassClassificationType;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bE\b\u0086\b\u0018\u0000 \u0094\u00012\u00020\u0001:\u0002\u0094\u0001B»\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b)\u0010(J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b*\u0010(J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b+\u0010(J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b,\u0010(J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b-\u0010(J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005HÂ\u0003¢\u0006\u0004\b.\u0010(J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005HÂ\u0003¢\u0006\u0004\b/\u0010(J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b0\u0010(J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÂ\u0003¢\u0006\u0004\b1\u0010(J!\u00105\u001a\u0002042\b\u00102\u001a\u0004\u0018\u00010\u00022\b\u00103\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u00108J\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0018\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bB\u0010;J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u00108J\u0012\u0010D\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u00108J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\bG\u0010(JÄ\u0002\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bJ\u00108J\u0010\u0010L\u001a\u00020KHÖ\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010Q\u001a\u00020P2\b\u0010O\u001a\u0004\u0018\u00010NHÖ\u0003¢\u0006\u0004\bQ\u0010RR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010S\u001a\u0004\bT\u00108R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010S\u001a\u0004\bU\u00108R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010VR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010VR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010VR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010VR\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010W\u001a\u0004\bX\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010Y\u001a\u0004\bZ\u0010=\"\u0004\b[\u0010\\R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010]\u001a\u0004\b^\u0010?\"\u0004\b_\u0010`R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010a\u001a\u0004\bb\u0010A\"\u0004\bc\u0010dR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010W\u001a\u0004\be\u0010;\"\u0004\bf\u0010gR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010S\u001a\u0004\bh\u00108\"\u0004\bi\u0010jR\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010VR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010VR\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010VR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010k\u001a\u0004\bl\u0010E\"\u0004\b5\u0010mR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bn\u00108R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010VR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010VR(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010V\u001a\u0004\bo\u0010(\"\u0004\bp\u0010qR\u0013\u0010s\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\br\u00108R\u0013\u0010u\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bt\u00108R\u0013\u0010w\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bv\u00108R\u0013\u0010y\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bx\u00108R\u0013\u0010{\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bz\u00108R\u0013\u0010}\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b|\u00108R\u0013\u0010\u007f\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b~\u00108R\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u00108R,\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u00108\"\u0005\b\u0084\u0001\u0010jR\u0016\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00188F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u00108R,\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u00108\"\u0005\b\u008c\u0001\u0010jR\u0016\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001a8F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R,\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0001\u00108\"\u0005\b\u0092\u0001\u0010j¨\u0006\u0095\u0001"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "Ljava/io/Serializable;", "", "firstName", "lastName", "Lcom/google/common/base/p;", "titleOptional", "middleNameOptional", "suffixOptional", "mepSerialNumberOptional", "dateOfBirthOptional", "", "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "guestIdentifiers", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "accessClassification", "Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;", "accessClassificationTo", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "shareClassification", "groupClassificationDescription", "ageOptional", "Lcom/disney/wdpro/friendsservices/model/Profile;", "parentGuestProfileOptional", "Lcom/disney/wdpro/friendsservices/model/dto/InviteStateDTO;", "inviteStateOptional", "Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;", "links", "guestType", "guestIdValueOptional", "avatarURLOptional", "avatarIdOptional", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Ljava/util/List;Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;Ljava/util/List;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", AnalyticsAttribute.TYPE_ATTRIBUTE, "getGuestIdentifier", "(Ljava/lang/String;)Ljava/lang/String;", "component3", "()Lcom/google/common/base/p;", "component4", "component5", "component6", "component7", "component14", "component15", "component16", "component19", "component20", "avatarLink", "selfLink", "", "setLinks", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component8", "()Ljava/util/List;", "component9", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "component10", "()Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;", "component11", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "component12", "component13", "component17", "()Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;", "component18", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Ljava/util/List;Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;Ljava/util/List;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirstName", "getLastName", "Lcom/google/common/base/p;", "Ljava/util/List;", "getGuestIdentifiers", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "getAccessClassification", "setAccessClassification", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;", "getAccessClassificationTo", "setAccessClassificationTo", "(Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;)V", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "getGroupClassification", "setGroupClassification", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "getShareClassification", "setShareClassification", "(Ljava/util/List;)V", "getGroupClassificationDescription", "setGroupClassificationDescription", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;", "getLinks", "(Lcom/disney/wdpro/friendsservices/model/dto/LinksDTO;)V", "getGuestType", "getAvatarIdOptional", "setAvatarIdOptional", "(Lcom/google/common/base/p;)V", "getXid", "xid", "getGuid", "guid", "getSwid", "swid", "getTitle", AlertDialogFragment.TITLE, "getMiddleName", "middleName", "getSuffix", "suffix", "getMepSerialNumber", "mepSerialNumber", "getDateOfBirth", "dateOfBirth", "value", "getAge", "setAge", "age", "getParentGuestProfile", "()Lcom/disney/wdpro/friendsservices/model/Profile;", "parentGuestProfile", "getGuestIdValue", DeepLinkFamilyAndFriends.GUEST_ID_VALUE, "getAvatarURL", "setAvatarURL", "avatarURL", "getInviteState", "()Lcom/disney/wdpro/friendsservices/model/dto/InviteStateDTO;", "inviteState", "getAvatarId", "setAvatarId", "avatarId", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendDTO.kt\ncom/disney/wdpro/friendsservices/model/dto/FriendDTO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1869#2,2:115\n*S KotlinDebug\n*F\n+ 1 FriendDTO.kt\ncom/disney/wdpro/friendsservices/model/dto/FriendDTO\n*L\n100#1:115,2\n*E\n"})
public final /* data */ class FriendDTO implements Serializable {

    @NotNull
    private static final String GUID = "guid";

    @NotNull
    private static final String SWID = "swid";

    @NotNull
    private static final String XID = "xid";

    @SerializedName("accessClassificationCode")
    @Nullable
    private AccessClassificationType accessClassification;

    @SerializedName("classificationTo")
    @Nullable
    private AccessClassificationTypeToDTO accessClassificationTo;

    @SerializedName("age")
    @NotNull
    private p<String> ageOptional;

    @SerializedName("avatarId")
    @NotNull
    private p<String> avatarIdOptional;

    @SerializedName("avatarURL")
    @NotNull
    private p<String> avatarURLOptional;

    @SerializedName("dateOfBirth")
    @NotNull
    private final p<String> dateOfBirthOptional;

    @Nullable
    private final String firstName;

    @SerializedName("groupClassificationCode")
    @Nullable
    private GroupClassificationType groupClassification;

    @Nullable
    private String groupClassificationDescription;

    @SerializedName(DeepLinkFamilyAndFriends.GUEST_ID_VALUE)
    @NotNull
    private p<String> guestIdValueOptional;

    @Nullable
    private final List<GuestIdentifier> guestIdentifiers;

    @SerializedName(alternate = {DeepLinkFamilyAndFriends.GUEST_ID_TYPE}, value = "guestType")
    @Nullable
    private final String guestType;

    @SerializedName("invite")
    @NotNull
    private p<InviteStateDTO> inviteStateOptional;

    @Nullable
    private final String lastName;

    @Nullable
    private LinksDTO links;

    @SerializedName("MEPSerialNumber")
    @NotNull
    private final p<String> mepSerialNumberOptional;

    @SerializedName("middleName")
    @NotNull
    private final p<String> middleNameOptional;

    @SerializedName("parentGuestProfile")
    @NotNull
    private final p<Profile> parentGuestProfileOptional;

    @SerializedName("shareClassificationCode")
    @Nullable
    private List<? extends SharePhotoPassClassificationType> shareClassification;

    @SerializedName("suffix")
    @NotNull
    private final p<String> suffixOptional;

    @SerializedName(AlertDialogFragment.TITLE)
    @NotNull
    private final p<String> titleOptional;

    public FriendDTO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    private final p<String> component14() {
        return this.ageOptional;
    }

    private final p<Profile> component15() {
        return this.parentGuestProfileOptional;
    }

    private final p<InviteStateDTO> component16() {
        return this.inviteStateOptional;
    }

    private final p<String> component19() {
        return this.guestIdValueOptional;
    }

    private final p<String> component20() {
        return this.avatarURLOptional;
    }

    private final p<String> component3() {
        return this.titleOptional;
    }

    private final p<String> component4() {
        return this.middleNameOptional;
    }

    private final p<String> component5() {
        return this.suffixOptional;
    }

    private final p<String> component6() {
        return this.mepSerialNumberOptional;
    }

    private final p<String> component7() {
        return this.dateOfBirthOptional;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FriendDTO copy$default(FriendDTO friendDTO, String str, String str2, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, List list, AccessClassificationType accessClassificationType, AccessClassificationTypeToDTO accessClassificationTypeToDTO, GroupClassificationType groupClassificationType, List list2, String str3, p pVar6, p pVar7, p pVar8, LinksDTO linksDTO, String str4, p pVar9, p pVar10, p pVar11, int i, Object obj) {
        p pVar12;
        p pVar13;
        String str5 = (i & 1) != 0 ? friendDTO.firstName : str;
        String str6 = (i & 2) != 0 ? friendDTO.lastName : str2;
        p pVar14 = (i & 4) != 0 ? friendDTO.titleOptional : pVar;
        p pVar15 = (i & 8) != 0 ? friendDTO.middleNameOptional : pVar2;
        p pVar16 = (i & 16) != 0 ? friendDTO.suffixOptional : pVar3;
        p pVar17 = (i & 32) != 0 ? friendDTO.mepSerialNumberOptional : pVar4;
        p pVar18 = (i & 64) != 0 ? friendDTO.dateOfBirthOptional : pVar5;
        List list3 = (i & 128) != 0 ? friendDTO.guestIdentifiers : list;
        AccessClassificationType accessClassificationType2 = (i & 256) != 0 ? friendDTO.accessClassification : accessClassificationType;
        AccessClassificationTypeToDTO accessClassificationTypeToDTO2 = (i & 512) != 0 ? friendDTO.accessClassificationTo : accessClassificationTypeToDTO;
        GroupClassificationType groupClassificationType2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? friendDTO.groupClassification : groupClassificationType;
        List list4 = (i & 2048) != 0 ? friendDTO.shareClassification : list2;
        String str7 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? friendDTO.groupClassificationDescription : str3;
        p pVar19 = (i & 8192) != 0 ? friendDTO.ageOptional : pVar6;
        String str8 = str5;
        p pVar20 = (i & 16384) != 0 ? friendDTO.parentGuestProfileOptional : pVar7;
        p pVar21 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? friendDTO.inviteStateOptional : pVar8;
        LinksDTO linksDTO2 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? friendDTO.links : linksDTO;
        String str9 = (i & 131072) != 0 ? friendDTO.guestType : str4;
        p pVar22 = (i & 262144) != 0 ? friendDTO.guestIdValueOptional : pVar9;
        p pVar23 = (i & 524288) != 0 ? friendDTO.avatarURLOptional : pVar10;
        if ((i & 1048576) != 0) {
            pVar13 = pVar23;
            pVar12 = friendDTO.avatarIdOptional;
        } else {
            pVar12 = pVar11;
            pVar13 = pVar23;
        }
        return friendDTO.copy(str8, str6, pVar14, pVar15, pVar16, pVar17, pVar18, list3, accessClassificationType2, accessClassificationTypeToDTO2, groupClassificationType2, list4, str7, pVar19, pVar20, pVar21, linksDTO2, str9, pVar22, pVar13, pVar12);
    }

    private final String getGuestIdentifier(String type) {
        List<GuestIdentifier> list = this.guestIdentifiers;
        if (list == null) {
            return null;
        }
        for (GuestIdentifier guestIdentifier : list) {
            if (StringsKt.equals(guestIdentifier.getType(), type, true)) {
                return guestIdentifier.getValue();
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AccessClassificationTypeToDTO getAccessClassificationTo() {
        return this.accessClassificationTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final List<SharePhotoPassClassificationType> component12() {
        return this.shareClassification;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGroupClassificationDescription() {
        return this.groupClassificationDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final LinksDTO getLinks() {
        return this.links;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getGuestType() {
        return this.guestType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final p<String> component21() {
        return this.avatarIdOptional;
    }

    @Nullable
    public final List<GuestIdentifier> component8() {
        return this.guestIdentifiers;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @NotNull
    public final FriendDTO copy(@Nullable String firstName, @Nullable String lastName, @NotNull p<String> titleOptional, @NotNull p<String> middleNameOptional, @NotNull p<String> suffixOptional, @NotNull p<String> mepSerialNumberOptional, @NotNull p<String> dateOfBirthOptional, @Nullable List<GuestIdentifier> guestIdentifiers, @Nullable AccessClassificationType accessClassification, @Nullable AccessClassificationTypeToDTO accessClassificationTo, @Nullable GroupClassificationType groupClassification, @Nullable List<? extends SharePhotoPassClassificationType> shareClassification, @Nullable String groupClassificationDescription, @NotNull p<String> ageOptional, @NotNull p<Profile> parentGuestProfileOptional, @NotNull p<InviteStateDTO> inviteStateOptional, @Nullable LinksDTO links, @Nullable String guestType, @NotNull p<String> guestIdValueOptional, @NotNull p<String> avatarURLOptional, @NotNull p<String> avatarIdOptional) {
        Intrinsics.checkNotNullParameter(titleOptional, "titleOptional");
        Intrinsics.checkNotNullParameter(middleNameOptional, "middleNameOptional");
        Intrinsics.checkNotNullParameter(suffixOptional, "suffixOptional");
        Intrinsics.checkNotNullParameter(mepSerialNumberOptional, "mepSerialNumberOptional");
        Intrinsics.checkNotNullParameter(dateOfBirthOptional, "dateOfBirthOptional");
        Intrinsics.checkNotNullParameter(ageOptional, "ageOptional");
        Intrinsics.checkNotNullParameter(parentGuestProfileOptional, "parentGuestProfileOptional");
        Intrinsics.checkNotNullParameter(inviteStateOptional, "inviteStateOptional");
        Intrinsics.checkNotNullParameter(guestIdValueOptional, "guestIdValueOptional");
        Intrinsics.checkNotNullParameter(avatarURLOptional, "avatarURLOptional");
        Intrinsics.checkNotNullParameter(avatarIdOptional, "avatarIdOptional");
        return new FriendDTO(firstName, lastName, titleOptional, middleNameOptional, suffixOptional, mepSerialNumberOptional, dateOfBirthOptional, guestIdentifiers, accessClassification, accessClassificationTo, groupClassification, shareClassification, groupClassificationDescription, ageOptional, parentGuestProfileOptional, inviteStateOptional, links, guestType, guestIdValueOptional, avatarURLOptional, avatarIdOptional);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendDTO)) {
            return false;
        }
        FriendDTO friendDTO = (FriendDTO) other;
        return Intrinsics.areEqual(this.firstName, friendDTO.firstName) && Intrinsics.areEqual(this.lastName, friendDTO.lastName) && Intrinsics.areEqual(this.titleOptional, friendDTO.titleOptional) && Intrinsics.areEqual(this.middleNameOptional, friendDTO.middleNameOptional) && Intrinsics.areEqual(this.suffixOptional, friendDTO.suffixOptional) && Intrinsics.areEqual(this.mepSerialNumberOptional, friendDTO.mepSerialNumberOptional) && Intrinsics.areEqual(this.dateOfBirthOptional, friendDTO.dateOfBirthOptional) && Intrinsics.areEqual(this.guestIdentifiers, friendDTO.guestIdentifiers) && this.accessClassification == friendDTO.accessClassification && Intrinsics.areEqual(this.accessClassificationTo, friendDTO.accessClassificationTo) && this.groupClassification == friendDTO.groupClassification && Intrinsics.areEqual(this.shareClassification, friendDTO.shareClassification) && Intrinsics.areEqual(this.groupClassificationDescription, friendDTO.groupClassificationDescription) && Intrinsics.areEqual(this.ageOptional, friendDTO.ageOptional) && Intrinsics.areEqual(this.parentGuestProfileOptional, friendDTO.parentGuestProfileOptional) && Intrinsics.areEqual(this.inviteStateOptional, friendDTO.inviteStateOptional) && Intrinsics.areEqual(this.links, friendDTO.links) && Intrinsics.areEqual(this.guestType, friendDTO.guestType) && Intrinsics.areEqual(this.guestIdValueOptional, friendDTO.guestIdValueOptional) && Intrinsics.areEqual(this.avatarURLOptional, friendDTO.avatarURLOptional) && Intrinsics.areEqual(this.avatarIdOptional, friendDTO.avatarIdOptional);
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final AccessClassificationTypeToDTO getAccessClassificationTo() {
        return this.accessClassificationTo;
    }

    @Nullable
    public final String getAge() {
        return (String) this.ageOptional.h();
    }

    @Nullable
    public final String getAvatarId() {
        return (String) this.avatarIdOptional.h();
    }

    @NotNull
    public final p<String> getAvatarIdOptional() {
        return this.avatarIdOptional;
    }

    @Nullable
    public final String getAvatarURL() {
        return (String) this.avatarURLOptional.h();
    }

    @Nullable
    public final String getDateOfBirth() {
        return (String) this.dateOfBirthOptional.h();
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final String getGroupClassificationDescription() {
        return this.groupClassificationDescription;
    }

    @Nullable
    public final String getGuestIdValue() {
        return (String) this.guestIdValueOptional.h();
    }

    @Nullable
    public final List<GuestIdentifier> getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    @Nullable
    public final String getGuestType() {
        return this.guestType;
    }

    @Nullable
    public final String getGuid() {
        return getGuestIdentifier("guid");
    }

    @Nullable
    public final InviteStateDTO getInviteState() {
        return (InviteStateDTO) this.inviteStateOptional.h();
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final LinksDTO getLinks() {
        return this.links;
    }

    @Nullable
    public final String getMepSerialNumber() {
        return (String) this.mepSerialNumberOptional.h();
    }

    @Nullable
    public final String getMiddleName() {
        return (String) this.middleNameOptional.h();
    }

    @Nullable
    public final Profile getParentGuestProfile() {
        return (Profile) this.parentGuestProfileOptional.h();
    }

    @Nullable
    public final List<SharePhotoPassClassificationType> getShareClassification() {
        return this.shareClassification;
    }

    @Nullable
    public final String getSuffix() {
        return (String) this.suffixOptional.h();
    }

    @Nullable
    public final String getSwid() {
        return getGuestIdentifier("swid");
    }

    @Nullable
    public final String getTitle() {
        return (String) this.titleOptional.h();
    }

    @Nullable
    public final String getXid() {
        return getGuestIdentifier("xid");
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.titleOptional.hashCode()) * 31) + this.middleNameOptional.hashCode()) * 31) + this.suffixOptional.hashCode()) * 31) + this.mepSerialNumberOptional.hashCode()) * 31) + this.dateOfBirthOptional.hashCode()) * 31;
        List<GuestIdentifier> list = this.guestIdentifiers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        AccessClassificationType accessClassificationType = this.accessClassification;
        int iHashCode4 = (iHashCode3 + (accessClassificationType == null ? 0 : accessClassificationType.hashCode())) * 31;
        AccessClassificationTypeToDTO accessClassificationTypeToDTO = this.accessClassificationTo;
        int iHashCode5 = (iHashCode4 + (accessClassificationTypeToDTO == null ? 0 : accessClassificationTypeToDTO.hashCode())) * 31;
        GroupClassificationType groupClassificationType = this.groupClassification;
        int iHashCode6 = (iHashCode5 + (groupClassificationType == null ? 0 : groupClassificationType.hashCode())) * 31;
        List<? extends SharePhotoPassClassificationType> list2 = this.shareClassification;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.groupClassificationDescription;
        int iHashCode8 = (((((((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.ageOptional.hashCode()) * 31) + this.parentGuestProfileOptional.hashCode()) * 31) + this.inviteStateOptional.hashCode()) * 31;
        LinksDTO linksDTO = this.links;
        int iHashCode9 = (iHashCode8 + (linksDTO == null ? 0 : linksDTO.hashCode())) * 31;
        String str4 = this.guestType;
        return ((((((iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.guestIdValueOptional.hashCode()) * 31) + this.avatarURLOptional.hashCode()) * 31) + this.avatarIdOptional.hashCode();
    }

    public final void setAccessClassification(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public final void setAccessClassificationTo(@Nullable AccessClassificationTypeToDTO accessClassificationTypeToDTO) {
        this.accessClassificationTo = accessClassificationTypeToDTO;
    }

    public final void setAge(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.ageOptional = pVarB;
    }

    public final void setAvatarId(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.avatarIdOptional = pVarB;
    }

    public final void setAvatarIdOptional(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.avatarIdOptional = pVar;
    }

    public final void setAvatarURL(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.avatarURLOptional = pVarB;
    }

    public final void setGroupClassification(@Nullable GroupClassificationType groupClassificationType) {
        this.groupClassification = groupClassificationType;
    }

    public final void setGroupClassificationDescription(@Nullable String str) {
        this.groupClassificationDescription = str;
    }

    public final void setLinks(@Nullable LinksDTO linksDTO) {
        this.links = linksDTO;
    }

    public final void setShareClassification(@Nullable List<? extends SharePhotoPassClassificationType> list) {
        this.shareClassification = list;
    }

    @NotNull
    public String toString() {
        return "FriendDTO(firstName=" + this.firstName + ", lastName=" + this.lastName + ", titleOptional=" + this.titleOptional + ", middleNameOptional=" + this.middleNameOptional + ", suffixOptional=" + this.suffixOptional + ", mepSerialNumberOptional=" + this.mepSerialNumberOptional + ", dateOfBirthOptional=" + this.dateOfBirthOptional + ", guestIdentifiers=" + this.guestIdentifiers + ", accessClassification=" + this.accessClassification + ", accessClassificationTo=" + this.accessClassificationTo + ", groupClassification=" + this.groupClassification + ", shareClassification=" + this.shareClassification + ", groupClassificationDescription=" + this.groupClassificationDescription + ", ageOptional=" + this.ageOptional + ", parentGuestProfileOptional=" + this.parentGuestProfileOptional + ", inviteStateOptional=" + this.inviteStateOptional + ", links=" + this.links + ", guestType=" + this.guestType + ", guestIdValueOptional=" + this.guestIdValueOptional + ", avatarURLOptional=" + this.avatarURLOptional + ", avatarIdOptional=" + this.avatarIdOptional + ")";
    }

    public FriendDTO(@Nullable String str, @Nullable String str2, @NotNull p<String> pVar, @NotNull p<String> pVar2, @NotNull p<String> pVar3, @NotNull p<String> pVar4, @NotNull p<String> pVar5, @Nullable List<GuestIdentifier> list, @Nullable AccessClassificationType accessClassificationType, @Nullable AccessClassificationTypeToDTO accessClassificationTypeToDTO, @Nullable GroupClassificationType groupClassificationType, @Nullable List<? extends SharePhotoPassClassificationType> list2, @Nullable String str3, @NotNull p<String> pVar6, @NotNull p<Profile> pVar7, @NotNull p<InviteStateDTO> pVar8, @Nullable LinksDTO linksDTO, @Nullable String str4, @NotNull p<String> pVar9, @NotNull p<String> pVar10, @NotNull p<String> pVar11) {
        Intrinsics.checkNotNullParameter(pVar, "titleOptional");
        Intrinsics.checkNotNullParameter(pVar2, "middleNameOptional");
        Intrinsics.checkNotNullParameter(pVar3, "suffixOptional");
        Intrinsics.checkNotNullParameter(pVar4, "mepSerialNumberOptional");
        Intrinsics.checkNotNullParameter(pVar5, "dateOfBirthOptional");
        Intrinsics.checkNotNullParameter(pVar6, "ageOptional");
        Intrinsics.checkNotNullParameter(pVar7, "parentGuestProfileOptional");
        Intrinsics.checkNotNullParameter(pVar8, "inviteStateOptional");
        Intrinsics.checkNotNullParameter(pVar9, "guestIdValueOptional");
        Intrinsics.checkNotNullParameter(pVar10, "avatarURLOptional");
        Intrinsics.checkNotNullParameter(pVar11, "avatarIdOptional");
        this.firstName = str;
        this.lastName = str2;
        this.titleOptional = pVar;
        this.middleNameOptional = pVar2;
        this.suffixOptional = pVar3;
        this.mepSerialNumberOptional = pVar4;
        this.dateOfBirthOptional = pVar5;
        this.guestIdentifiers = list;
        this.accessClassification = accessClassificationType;
        this.accessClassificationTo = accessClassificationTypeToDTO;
        this.groupClassification = groupClassificationType;
        this.shareClassification = list2;
        this.groupClassificationDescription = str3;
        this.ageOptional = pVar6;
        this.parentGuestProfileOptional = pVar7;
        this.inviteStateOptional = pVar8;
        this.links = linksDTO;
        this.guestType = str4;
        this.guestIdValueOptional = pVar9;
        this.avatarURLOptional = pVar10;
        this.avatarIdOptional = pVar11;
    }

    public final void setLinks(@Nullable String avatarLink, @Nullable String selfLink) {
        this.links = new LinksDTO(avatarLink, selfLink);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FriendDTO(String str, String str2, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, List list, AccessClassificationType accessClassificationType, AccessClassificationTypeToDTO accessClassificationTypeToDTO, GroupClassificationType groupClassificationType, List list2, String str3, p pVar6, p pVar7, p pVar8, LinksDTO linksDTO, String str4, p pVar9, p pVar10, p pVar11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        p pVarA;
        p pVarA2;
        p pVarA3;
        p pVarA4;
        p pVarA5;
        p pVarA6;
        p pVarA7;
        p pVarA8;
        p pVarA9;
        p pVarA10;
        p pVar12;
        p pVar13;
        String str5 = (i & 1) != 0 ? null : str;
        String str6 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        } else {
            pVarA = pVar;
        }
        if ((i & 8) != 0) {
            pVarA2 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        } else {
            pVarA2 = pVar2;
        }
        if ((i & 16) != 0) {
            pVarA3 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
        } else {
            pVarA3 = pVar3;
        }
        if ((i & 32) != 0) {
            pVarA4 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA4, "absent(...)");
        } else {
            pVarA4 = pVar4;
        }
        if ((i & 64) != 0) {
            pVarA5 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA5, "absent(...)");
        } else {
            pVarA5 = pVar5;
        }
        List list3 = (i & 128) != 0 ? null : list;
        AccessClassificationType accessClassificationType2 = (i & 256) != 0 ? null : accessClassificationType;
        AccessClassificationTypeToDTO accessClassificationTypeToDTO2 = (i & 512) != 0 ? null : accessClassificationTypeToDTO;
        GroupClassificationType groupClassificationType2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : groupClassificationType;
        List list4 = (i & 2048) != 0 ? null : list2;
        String str7 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : str3;
        if ((i & 8192) != 0) {
            pVarA6 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA6, "absent(...)");
        } else {
            pVarA6 = pVar6;
        }
        String str8 = str5;
        if ((i & 16384) != 0) {
            pVarA7 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA7, "absent(...)");
        } else {
            pVarA7 = pVar7;
        }
        if ((i & MessageValidator.MAX_MESSAGE_LEN) != 0) {
            pVarA8 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA8, "absent(...)");
        } else {
            pVarA8 = pVar8;
        }
        LinksDTO linksDTO2 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : linksDTO;
        String str9 = (i & 131072) != 0 ? null : str4;
        p pVar14 = pVarA8;
        if ((i & 262144) != 0) {
            pVarA9 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA9, "absent(...)");
        } else {
            pVarA9 = pVar9;
        }
        p pVar15 = pVarA9;
        if ((i & 524288) != 0) {
            pVarA10 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA10, "absent(...)");
        } else {
            pVarA10 = pVar10;
        }
        if ((i & 1048576) != 0) {
            p pVar16 = pVarA10;
            p pVarA11 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA11, "absent(...)");
            pVar13 = pVar16;
            pVar12 = pVarA11;
        } else {
            pVar12 = pVar11;
            pVar13 = pVarA10;
        }
        this(str8, str6, pVarA, pVarA2, pVarA3, pVarA4, pVarA5, list3, accessClassificationType2, accessClassificationTypeToDTO2, groupClassificationType2, list4, str7, pVarA6, pVarA7, pVar14, linksDTO2, str9, pVar15, pVar13, pVar12);
    }
}
