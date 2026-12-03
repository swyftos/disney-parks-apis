package jp.tokyodisneyresort.portalapp.ui.main.my;

import U7.C1911O0;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.properties.ObservableProperty;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\bS\u0018\u0000 ú\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,&B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\u000eJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u000eJ\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010.\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R7\u00106\u001a\b\u0012\u0004\u0012\u00020/0\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\fR*\u0010;\u001a\u0002072\u0006\u00108\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R.\u0010F\u001a\u0004\u0018\u00010?2\b\u00108\u001a\u0004\u0018\u00010?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER6\u0010L\u001a\b\u0012\u0004\u0012\u00020G0\u00072\f\u00108\u001a\b\u0012\u0004\u0012\u00020G0\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u00104\"\u0004\bK\u0010\fR*\u0010R\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010\u0011\"\u0004\bP\u0010QR.\u0010Z\u001a\u0004\u0018\u00010S2\b\u00108\u001a\u0004\u0018\u00010S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR6\u0010_\u001a\b\u0012\u0004\u0012\u00020[0\u00072\f\u00108\u001a\b\u0012\u0004\u0012\u00020[0\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010I\u001a\u0004\b]\u00104\"\u0004\b^\u0010\fR6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u00108\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010I\u001a\u0004\ba\u00104\"\u0004\bb\u0010\fR(\u0010f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010I\u001a\u0004\bd\u00104\"\u0004\be\u0010\fR\u001c\u0010h\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010IR*\u0010p\u001a\u00020i2\u0006\u00108\u001a\u00020i8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR*\u0010t\u001a\u0002072\u0006\u00108\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010:\u001a\u0004\br\u0010<\"\u0004\bs\u0010>R.\u0010|\u001a\u0004\u0018\u00010u2\b\u00108\u001a\u0004\u0018\u00010u8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R8\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020}0\u00072\f\u00108\u001a\b\u0012\u0004\u0012\u00020}0\u00078\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010I\u001a\u0004\b\u007f\u00104\"\u0005\b\u0080\u0001\u0010\fR<\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u00072\r\u00108\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010I\u001a\u0005\b\u0084\u0001\u00104\"\u0005\b\u0085\u0001\u0010\fR0\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R7\u0010\u0097\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0090\u0001\u0012\u0004\u0012\u00020\n0\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R0\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0089\u0001\u001a\u0006\b\u0099\u0001\u0010\u008b\u0001\"\u0006\b\u009a\u0001\u0010\u008d\u0001R0\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u0089\u0001\u001a\u0006\b\u009d\u0001\u0010\u008b\u0001\"\u0006\b\u009e\u0001\u0010\u008d\u0001R6\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u0092\u0001\u001a\u0006\b¡\u0001\u0010\u0094\u0001\"\u0006\b¢\u0001\u0010\u0096\u0001R6\u0010§\u0001\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010\u0092\u0001\u001a\u0006\b¥\u0001\u0010\u0094\u0001\"\u0006\b¦\u0001\u0010\u0096\u0001R<\u0010¯\u0001\u001a\u0015\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R0\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010\u0089\u0001\u001a\u0006\b±\u0001\u0010\u008b\u0001\"\u0006\b²\u0001\u0010\u008d\u0001R0\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010\u0089\u0001\u001a\u0006\bµ\u0001\u0010\u008b\u0001\"\u0006\b¶\u0001\u0010\u008d\u0001R0\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010\u0089\u0001\u001a\u0006\b¹\u0001\u0010\u008b\u0001\"\u0006\bº\u0001\u0010\u008d\u0001R6\u0010¿\u0001\u001a\u000f\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\n0\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010\u0092\u0001\u001a\u0006\b½\u0001\u0010\u0094\u0001\"\u0006\b¾\u0001\u0010\u0096\u0001R7\u0010Ã\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020\n0\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010\u0092\u0001\u001a\u0006\bÁ\u0001\u0010\u0094\u0001\"\u0006\bÂ\u0001\u0010\u0096\u0001R0\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010\u0089\u0001\u001a\u0006\bÅ\u0001\u0010\u008b\u0001\"\u0006\bÆ\u0001\u0010\u008d\u0001R0\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010\u0089\u0001\u001a\u0006\bÉ\u0001\u0010\u008b\u0001\"\u0006\bÊ\u0001\u0010\u008d\u0001R0\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010\u0089\u0001\u001a\u0006\bÍ\u0001\u0010\u008b\u0001\"\u0006\bÎ\u0001\u0010\u008d\u0001R0\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010\u0089\u0001\u001a\u0006\bÑ\u0001\u0010\u008b\u0001\"\u0006\bÒ\u0001\u0010\u008d\u0001R0\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010\u0089\u0001\u001a\u0006\bÕ\u0001\u0010\u008b\u0001\"\u0006\bÖ\u0001\u0010\u008d\u0001R/\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bN\u0010\u0089\u0001\u001a\u0006\bØ\u0001\u0010\u008b\u0001\"\u0006\bÙ\u0001\u0010\u008d\u0001R0\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010\u0089\u0001\u001a\u0006\bÜ\u0001\u0010\u008b\u0001\"\u0006\bÝ\u0001\u0010\u008d\u0001R0\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010\u0089\u0001\u001a\u0006\bà\u0001\u0010\u008b\u0001\"\u0006\bá\u0001\u0010\u008d\u0001R0\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010\u0089\u0001\u001a\u0006\bä\u0001\u0010\u008b\u0001\"\u0006\bå\u0001\u0010\u008d\u0001R0\u0010ê\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bç\u0001\u0010\u0089\u0001\u001a\u0006\bè\u0001\u0010\u008b\u0001\"\u0006\bé\u0001\u0010\u008d\u0001R0\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bë\u0001\u0010\u0089\u0001\u001a\u0006\bì\u0001\u0010\u008b\u0001\"\u0006\bí\u0001\u0010\u008d\u0001R*\u0010ô\u0001\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b:\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R&\u0010ö\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bõ\u0001\u0010:\u001a\u0005\bö\u0001\u0010<\"\u0005\b÷\u0001\u0010>R\u0013\u0010ù\u0001\u001a\u00020\u000f8F¢\u0006\u0007\u001a\u0005\bø\u0001\u0010\u0011¨\u0006û\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/i0;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "LP7/e;", "allReservations", "Lza/G;", "K", "(Ljava/util/List;)V", "j1", "()V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "u0", "v0", "w0", "a", "Landroid/content/Context;", "L", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "<set-?>", "c", "Lkotlin/properties/d;", "M", "()Ljava/util/List;", "B0", "myItems", "", "value", "d", "Z", "isLoggedIn", "()Z", "A0", "(Z)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "e", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "getUserInfo", "()Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "i1", "(Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;)V", "userInfo", "Ljava/util/Date;", "f", "Ljava/util/List;", "getSelectableUseDateList", "a1", "selectableUseDateList", "g", "I", "getSelectedDatePosition", "c1", "(I)V", "selectedDatePosition", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i0$b;", "h", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i0$b;", "getTicketListItem", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/i0$b;", "h1", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/i0$b;)V", "ticketListItem", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "i", "getSmartKeys", "f1", "smartKeys", "j", "getAllReservations", "x0", "k", "R", "setReservations", "reservations", "l", "endedReservations", "", "m", "Ljava/lang/String;", "getPhotoImageUrl", "()Ljava/lang/String;", "Z0", "(Ljava/lang/String;)V", "photoImageUrl", "n", "getShowPhotoNewBadge", "e1", "showPhotoNewBadge", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "o", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "getExperienceShareGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "z0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "experienceShareGroup", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "p", "getSpotlightList", "g1", "spotlightList", "LO7/i;", "q", "getDataUtilizationList", "y0", "dataUtilizationList", "Lkotlin/Function0;", "r", "LKa/a;", "P", "()LKa/a;", "X0", "(LKa/a;)V", "onClickUserSettingListener", "Lkotlin/Function1;", "", "s", "LKa/l;", "N", "()LKa/l;", "C0", "(LKa/l;)V", "onClickAvatarSettingListener", "t", "getOnClickTicketLinkListener", "U0", "onClickTicketLinkListener", "u", "O", "E0", "onClickDateSelectMenuListener", "v", "getOnClickScheduleListener", "R0", "onClickScheduleListener", "w", "getOnClickScheduleDetailListener", "Q0", "onClickScheduleDetailListener", "Lkotlin/Function2;", "x", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "V0", "(LKa/p;)V", "onClickTicketListener", "y", "getOnClickPhotoKey", "L0", "onClickPhotoKey", "z", "getOnClickPhotoMap", "M0", "onClickPhotoMap", "A", "getOnClickPhotoCard", "K0", "onClickPhotoCard", "B", "getOnClickSpotLightListener", "T0", "onClickSpotLightListener", "C", "getOnClickDataUtilization", "D0", "onClickDataUtilization", "D", "getOnClickExperienceShareGroup", "G0", "onClickExperienceShareGroup", "E", "getOnClickRestaurantReservationListener", "P0", "onClickRestaurantReservationListener", "F", "getOnClickShowRestaurantReservationListener", "S0", "onClickShowRestaurantReservationListener", "G", "getOnClickHotelReservationListener", "I0", "onClickHotelReservationListener", "H", "getOnClickVpReservationListener", "Y0", "onClickVpReservationListener", "getOnClickFastPass", "H0", "onClickFastPass", "J", "getOnClickEntryRequest", "F0", "onClickEntryRequest", "V", "getOnClickPremierAccess", "N0", "onClickPremierAccess", "W", "getOnClickTicketReservationListener", "W0", "onClickTicketReservationListener", "X", "getOnClickPriorityPass", "O0", "onClickPriorityPass", "Y", "getOnClickMobileOrder", "J0", "onClickMobileOrder", "Ljava/util/Date;", "S", "()Ljava/util/Date;", "b1", "(Ljava/util/Date;)V", "selectedDate", "i0", "isSelectedUserAvatar", "d1", "Q", "planCountPosition", "j0", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1179i0 extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPhotoCard;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Ka.l<? super Spotlight, p079za.G> onClickSpotLightListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Ka.l<? super O7.i, p079za.G> onClickDataUtilization;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickExperienceShareGroup;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickRestaurantReservationListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickShowRestaurantReservationListener;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickHotelReservationListener;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickVpReservationListener;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickFastPass;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickEntryRequest;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPremierAccess;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickTicketReservationListener;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPriorityPass;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickMobileOrder;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p032kotlin.properties.d myItems;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isLoggedIn;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private UserInfoRealmObject userInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private List<? extends Date> selectableUseDateList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int selectedDatePosition;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private TicketViewData ticketListItem;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List<? extends SmartKeyRealmObject> smartKeys;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private boolean isSelectedUserAvatar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private List<? extends P7.e> allReservations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private List<? extends P7.e> reservations;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private List<? extends P7.e> endedReservations;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private String photoImageUrl;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean showPhotoNewBadge;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private PartyGroup experienceShareGroup;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private List<? extends Spotlight> spotlightList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private List<O7.i> dataUtilizationList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickUserSettingListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Ka.l<? super Long, p079za.G> onClickAvatarSettingListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickTicketLinkListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickDateSelectMenuListener;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Ka.l<? super P7.e, p079za.G> onClickScheduleListener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Ka.l<? super P7.e, p079za.G> onClickScheduleDetailListener;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p079za.G> onClickTicketListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPhotoKey;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickPhotoMap;
    static final /* synthetic */ Qa.m<Object>[] k0 = {p032kotlin.jvm.internal.O.d(new p032kotlin.jvm.internal.A(C1179i0.class, "myItems", "getMyItems()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$b, reason: from toString */
    /* JADX INFO: compiled from: MyRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/i0$b;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketViewData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private TicketGroupV3 ticketGroup;

        public TicketViewData(TicketGroupV3 ticketGroupV3) {
            this.ticketGroup = ticketGroupV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupV3 getTicketGroup() {
            return this.ticketGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketViewData) && C1346t.a(this.ticketGroup, ((TicketViewData) other).ticketGroup);
        }

        public int hashCode() {
            TicketGroupV3 ticketGroupV3 = this.ticketGroup;
            if (ticketGroupV3 == null) {
                return 0;
            }
            return ticketGroupV3.hashCode();
        }

        public String toString() {
            return "TicketViewData(ticketGroup=" + this.ticketGroup + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1179i0.this.P().invoke();
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1179i0.this.P().invoke();
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$e */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ B4 a;
        final /* synthetic */ C1179i0 b;

        public e(B4 b4, C1179i0 c1179i0) {
            this.a = b4;
            this.b = c1179i0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC1257y.UserInfoItem userInfoItem = this.a.getUserInfoItem();
            if (userInfoItem != null) {
                this.b.N().invoke(Long.valueOf(userInfoItem.getAvatarId()));
            }
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$f */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C1179i0 b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$f$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public f(View view, C1179i0 c1179i0) {
            this.a = view;
            this.b = c1179i0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.O().invoke();
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$g */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1179i0.this.getContext().startActivity(new Intent(C1179i0.this.getContext(), (Class<?>) ParkInformationActivity.class));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$h */
    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/i0$h", "Lkotlin/properties/b;", "LQa/m;", "property", "oldValue", "newValue", "Lza/G;", "afterChange", "(LQa/m;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h extends ObservableProperty<List<? extends AbstractC1257y>> {
        final /* synthetic */ C1179i0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Object obj, C1179i0 c1179i0) {
            super(obj);
            this.a = c1179i0;
        }

        @Override // p032kotlin.properties.ObservableProperty
        protected void afterChange(Qa.m<?> property, List<? extends AbstractC1257y> oldValue, List<? extends AbstractC1257y> newValue) {
            C1346t.f(property, "property");
            new C1252x(oldValue, newValue).c().c(this.a);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i0$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Spotlight) t).N9()), Long.valueOf(((Spotlight) t2).N9()));
        }
    }

    public C1179i0(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        p032kotlin.properties.a aVar = p032kotlin.properties.a.a;
        this.myItems = new h(C1321q.k(), this);
        this.selectableUseDateList = C1321q.k();
        this.smartKeys = C1321q.k();
        this.allReservations = C1321q.k();
        this.reservations = C1321q.k();
        this.endedReservations = C1321q.k();
        this.photoImageUrl = "";
        this.spotlightList = C1321q.k();
        this.dataUtilizationList = C1321q.k();
        this.onClickUserSettingListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.c0
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.o0();
            }
        };
        this.onClickAvatarSettingListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1179i0.T(((Long) obj).longValue());
            }
        };
        this.onClickTicketLinkListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Q
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.l0();
            }
        };
        this.onClickDateSelectMenuListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.T
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.V();
            }
        };
        this.onClickScheduleListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1179i0.i0((P7.e) obj);
            }
        };
        this.onClickScheduleDetailListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1179i0.h0((P7.e) obj);
            }
        };
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.W
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return C1179i0.m0((Date) obj, ((Integer) obj2).intValue());
            }
        };
        this.onClickPhotoKey = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.X
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.c0();
            }
        };
        this.onClickPhotoMap = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Y
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.d0();
            }
        };
        this.onClickPhotoCard = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.Z
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.b0();
            }
        };
        this.onClickSpotLightListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1179i0.k0((Spotlight) obj);
            }
        };
        this.onClickDataUtilization = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1179i0.U((O7.i) obj);
            }
        };
        this.onClickExperienceShareGroup = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f0
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.X();
            }
        };
        this.onClickRestaurantReservationListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g0
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.g0();
            }
        };
        this.onClickShowRestaurantReservationListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h0
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.j0();
            }
        };
        this.onClickHotelReservationListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.H
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.Z();
            }
        };
        this.onClickVpReservationListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.I
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.p0();
            }
        };
        this.onClickFastPass = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.J
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.Y();
            }
        };
        this.onClickEntryRequest = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.K
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.W();
            }
        };
        this.onClickPremierAccess = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.L
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.e0();
            }
        };
        this.onClickTicketReservationListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.N
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.n0();
            }
        };
        this.onClickPriorityPass = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.O
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.f0();
            }
        };
        this.onClickMobileOrder = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.P
            @Override // Ka.a
            public final Object invoke() {
                return C1179i0.a0();
            }
        };
        this.selectedDate = (Date) C1321q.n0(this.selectableUseDateList);
        j1();
    }

    private final void B0(List<? extends AbstractC1257y> list) {
        this.myItems.setValue(this, k0[0], list);
    }

    private final void K(List<? extends P7.e> allReservations) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : allReservations) {
            if (!C1911O0.w((P7.e) obj)) {
                arrayList.add(obj);
            }
        }
        this.reservations = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : allReservations) {
            if (C1911O0.w((P7.e) obj2)) {
                arrayList2.add(obj2);
            }
        }
        this.endedReservations = arrayList2;
        j1();
    }

    private final List<AbstractC1257y> M() {
        return (List) this.myItems.getValue(this, k0[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T(long j) {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U(O7.i it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G V() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G h0(P7.e it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G i0(P7.e it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G j0() {
        return p079za.G.a;
    }

    private final void j1() {
        Object next;
        ArrayList arrayList = new ArrayList();
        List<AbstractC1257y> listM = M();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM) {
            if (obj instanceof AbstractC1257y.UserInfoItem) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AbstractC1257y.UserInfoItem userInfoItem = (AbstractC1257y.UserInfoItem) next;
            UserInfoRealmObject userInfoRealmObject = this.userInfo;
            if (userInfoRealmObject != null && userInfoItem.getAvatarId() == userInfoRealmObject.an()) {
                break;
            }
        }
        AbstractC1257y.UserInfoItem userInfoItem2 = (AbstractC1257y.UserInfoItem) next;
        arrayList.add(AbstractC1257y.UserInfoItem.INSTANCE.a(this.userInfo, this.isLoggedIn, this.isSelectedUserAvatar, userInfoItem2 != null ? userInfoItem2.getIsRefreshAvatarIcon() : false, userInfoItem2 != null ? userInfoItem2.getIsReplayEventAnimation() : false));
        if (!this.selectableUseDateList.isEmpty()) {
            arrayList.add(new AbstractC1257y.DateSelectItem(this.selectableUseDateList, this.selectedDatePosition));
        }
        if (!this.selectableUseDateList.isEmpty()) {
            UserInfoRealmObject userInfoRealmObject2 = this.userInfo;
            arrayList.add(new AbstractC1257y.ExperienceShareGroupItem(userInfoRealmObject2 != null ? userInfoRealmObject2.bn() : null, this.experienceShareGroup));
        }
        arrayList.add(AbstractC1257y.m.c);
        TicketViewData ticketViewData = this.ticketListItem;
        if (ticketViewData != null) {
            arrayList.add(new AbstractC1257y.TicketListItem(ticketViewData.getTicketGroup()));
        }
        arrayList.add(AbstractC1257y.o.c);
        arrayList.add(AbstractC1257y.j.c);
        if (!this.smartKeys.isEmpty()) {
            arrayList.add(new AbstractC1257y.SmartCheckInItem(this.smartKeys, this.selectedDate));
        }
        arrayList.add(new AbstractC1257y.i());
        if (!this.reservations.isEmpty()) {
            arrayList.add(new AbstractC1257y.g(this.reservations.size()));
            List<? extends P7.e> list = this.reservations;
            ArrayList arrayList3 = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new AbstractC1257y.h((P7.e) it2.next()));
            }
            C1321q.B(arrayList, arrayList3);
        }
        if (!this.endedReservations.isEmpty()) {
            arrayList.add(AbstractC1257y.d.c);
            List<? extends P7.e> list2 = this.endedReservations;
            ArrayList arrayList4 = new ArrayList(C1321q.v(list2, 10));
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(new AbstractC1257y.EndedMyPlanItem((P7.e) it3.next()));
            }
            C1321q.B(arrayList, arrayList4);
        }
        if (!this.dataUtilizationList.isEmpty()) {
            arrayList.add(new AbstractC1257y.DataUtilizationItem(this.dataUtilizationList));
        }
        arrayList.add(new AbstractC1257y.MyPhotoItem(this.photoImageUrl, this.showPhotoNewBadge));
        if (!this.spotlightList.isEmpty()) {
            arrayList.add(new AbstractC1257y.SpotLightItem(this.spotlightList));
        }
        B0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G k0(Spotlight it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G m0(Date date, int i2) {
        C1346t.f(date, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G q0(C1179i0 c1179i0, D d2) {
        Object objO0 = C1321q.o0(c1179i0.M(), d2.getBindingAdapterPosition());
        AbstractC1257y.h hVar = objO0 instanceof AbstractC1257y.h ? (AbstractC1257y.h) objO0 : null;
        if (hVar != null) {
            c1179i0.onClickScheduleListener.invoke(hVar.getReservation());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r0(C1179i0 c1179i0, D d2) {
        Object objO0 = C1321q.o0(c1179i0.M(), d2.getBindingAdapterPosition());
        AbstractC1257y.h hVar = objO0 instanceof AbstractC1257y.h ? (AbstractC1257y.h) objO0 : null;
        if (hVar != null) {
            c1179i0.onClickScheduleDetailListener.invoke(hVar.getReservation());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G s0(C1179i0 c1179i0, C1198m c1198m) {
        AbstractC1257y abstractC1257y = c1179i0.M().get(c1198m.getAdapterPosition());
        C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.EndedMyPlanItem");
        c1179i0.onClickScheduleListener.invoke(((AbstractC1257y.EndedMyPlanItem) abstractC1257y).getReservation());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t0(C1179i0 c1179i0, C1198m c1198m) {
        AbstractC1257y abstractC1257y = c1179i0.M().get(c1198m.getAdapterPosition());
        C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.EndedMyPlanItem");
        c1179i0.onClickScheduleDetailListener.invoke(((AbstractC1257y.EndedMyPlanItem) abstractC1257y).getReservation());
        return p079za.G.a;
    }

    public final void A0(boolean z) {
        if (this.isLoggedIn == z) {
            return;
        }
        this.isLoggedIn = z;
        j1();
    }

    public final void C0(Ka.l<? super Long, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickAvatarSettingListener = lVar;
    }

    public final void D0(Ka.l<? super O7.i, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickDataUtilization = lVar;
    }

    public final void E0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickDateSelectMenuListener = aVar;
    }

    public final void F0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickEntryRequest = aVar;
    }

    public final void G0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickExperienceShareGroup = aVar;
    }

    public final void H0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickFastPass = aVar;
    }

    public final void I0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickHotelReservationListener = aVar;
    }

    public final void J0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickMobileOrder = aVar;
    }

    public final void K0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickPhotoCard = aVar;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final void L0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickPhotoKey = aVar;
    }

    public final void M0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickPhotoMap = aVar;
    }

    public final Ka.l<Long, p079za.G> N() {
        return this.onClickAvatarSettingListener;
    }

    public final void N0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickPremierAccess = aVar;
    }

    public final Ka.a<p079za.G> O() {
        return this.onClickDateSelectMenuListener;
    }

    public final void O0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickPriorityPass = aVar;
    }

    public final Ka.a<p079za.G> P() {
        return this.onClickUserSettingListener;
    }

    public final void P0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickRestaurantReservationListener = aVar;
    }

    public final int Q() {
        Object next;
        Iterator<T> it = M().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((AbstractC1257y) next) instanceof AbstractC1257y.g));
        abstractC1257y = (AbstractC1257y) next;
        if (abstractC1257y == null) {
            for (AbstractC1257y abstractC1257y : M()) {
                if (abstractC1257y instanceof AbstractC1257y.i) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return M().indexOf(abstractC1257y);
    }

    public final void Q0(Ka.l<? super P7.e, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickScheduleDetailListener = lVar;
    }

    public final List<P7.e> R() {
        return this.reservations;
    }

    public final void R0(Ka.l<? super P7.e, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickScheduleListener = lVar;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public final void S0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickShowRestaurantReservationListener = aVar;
    }

    public final void T0(Ka.l<? super Spotlight, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickSpotLightListener = lVar;
    }

    public final void U0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickTicketLinkListener = aVar;
    }

    public final void V0(Ka.p<? super Date, ? super Integer, p079za.G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickTicketListener = pVar;
    }

    public final void W0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickTicketReservationListener = aVar;
    }

    public final void X0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickUserSettingListener = aVar;
    }

    public final void Y0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickVpReservationListener = aVar;
    }

    public final void Z0(String value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.photoImageUrl, value)) {
            return;
        }
        this.photoImageUrl = value;
        j1();
    }

    public final void a1(List<? extends Date> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectableUseDateList, value)) {
            return;
        }
        this.selectableUseDateList = value;
        j1();
        Date date = this.selectedDate;
        if (date == null || !value.contains(date)) {
            return;
        }
        c1(value.indexOf(date));
    }

    public final void b1(Date date) {
        this.selectedDate = date;
    }

    public final void c1(int i2) {
        if (this.selectedDatePosition == i2) {
            return;
        }
        this.selectedDatePosition = i2;
        j1();
    }

    public final void d1(boolean z) {
        this.isSelectedUserAvatar = z;
    }

    public final void e1(boolean z) {
        if (this.showPhotoNewBadge == z) {
            return;
        }
        this.showPhotoNewBadge = z;
        j1();
    }

    public final void f1(List<? extends SmartKeyRealmObject> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.smartKeys, value)) {
            return;
        }
        this.smartKeys = value;
        j1();
    }

    public final void g1(List<? extends Spotlight> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.spotlightList, value)) {
            return;
        }
        this.spotlightList = C1321q.T0(value, new i());
        j1();
    }

    public int getItemCount() {
        return M().size();
    }

    public int getItemViewType(int position) {
        return M().get(position).getViewType();
    }

    public final void h1(TicketViewData ticketViewData) {
        if (C1346t.a(this.ticketListItem, ticketViewData)) {
            return;
        }
        this.ticketListItem = ticketViewData;
        j1();
    }

    public final void i1(UserInfoRealmObject userInfoRealmObject) {
        if (C1346t.a(this.userInfo, userInfoRealmObject)) {
            return;
        }
        this.userInfo = userInfoRealmObject;
        j1();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        AbstractC1257y abstractC1257y = M().get(position);
        if (!C1321q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (C1346t.a(obj, "payload_avatar") && (holder instanceof B4) && (abstractC1257y instanceof AbstractC1257y.UserInfoItem)) {
                B4 b4 = (B4) holder;
                AbstractC1257y.UserInfoItem userInfoItem = (AbstractC1257y.UserInfoItem) abstractC1257y;
                b4.j(userInfoItem);
                b4.f().b(userInfoItem.getAvatarUrl(), userInfoItem.getAvatarAnimationUrl());
            } else if (C1346t.a(obj, "payload_ticket_list") && (holder instanceof v4) && (abstractC1257y instanceof AbstractC1257y.TicketListItem)) {
                ((v4) holder).e((AbstractC1257y.TicketListItem) abstractC1257y);
            }
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        switch (viewType) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
                View viewInflate = this.layoutInflater.inflate(R.layout.list_item_user_name, parent, false);
                C1346t.e(viewInflate, "inflate(...)");
                B4 b4 = new B4(viewInflate);
                b4.i().setOnClickListener(new c());
                b4.h().setOnClickListener(new d());
                b4.f().setOnClickListener(new e(b4, this));
                return b4;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                View viewInflate2 = this.layoutInflater.inflate(R.layout.list_item_date_select, parent, false);
                C1346t.e(viewInflate2, "inflate(...)");
                C1183j c1183j = new C1183j(viewInflate2);
                ConstraintLayout constraintLayoutF = c1183j.f();
                constraintLayoutF.setOnClickListener(new f(constraintLayoutF, this));
                return c1183j;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                View viewInflate3 = this.layoutInflater.inflate(R.layout.list_item_ticket_title, parent, false);
                C1346t.e(viewInflate3, "inflate(...)");
                return new s4(viewInflate3);
            case 3:
                View viewInflate4 = this.layoutInflater.inflate(R.layout.list_item_ticket_list, parent, false);
                C1346t.e(viewInflate4, "inflate(...)");
                v4 v4Var = new v4(viewInflate4);
                v4Var.f().setOnClickTicketListener(this.onClickTicketListener);
                return v4Var;
            case 4:
                ArrayList arrayList = new ArrayList();
                B3 b3 = new B3();
                b3.g(R.drawable.icon_buy_ticket_01);
                b3.f(this.context.getString(R.string.label_my_tab_buy_ticket));
                b3.h(this.onClickTicketReservationListener);
                arrayList.add(b3);
                B3 b5 = new B3();
                b5.g(R.drawable.icon_ticket_scan_01);
                b5.f(this.context.getString(R.string.label_my_tab_ticket_link));
                b5.h(this.onClickTicketLinkListener);
                arrayList.add(b5);
                View viewInflate5 = this.layoutInflater.inflate(R.layout.list_item_ticket_menu, parent, false);
                C1346t.e(viewInflate5, "inflate(...)");
                x4 x4Var = new x4(viewInflate5);
                OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerViewE = x4Var.e();
                C3 c3 = new C3(this.context);
                c3.l(arrayList);
                olcHorizontalMenuRecyclerViewE.setButtonAdapter(c3);
                return x4Var;
            case 5:
                View viewInflate6 = this.layoutInflater.inflate(R.layout.list_item_park_information, parent, false);
                C1346t.e(viewInflate6, "inflate(...)");
                F3 f3 = new F3(viewInflate6);
                f3.e().setOnClickListener(new g());
                return f3;
            case 6:
                ArrayList arrayList2 = new ArrayList();
                B3 b6 = new B3();
                b6.g(R.drawable.icon_72_dpa_blue);
                b6.f(this.context.getString(R.string.label_premier_access));
                b6.h(this.onClickPremierAccess);
                arrayList2.add(b6);
                v8.b bVar = v8.b.a;
                if (bVar.e()) {
                    B3 b7 = new B3();
                    b7.g(R.drawable.icon_72_pp_blue);
                    b7.f(this.context.getString(R.string.label_priority_pass));
                    b7.h(this.onClickPriorityPass);
                    arrayList2.add(b7);
                }
                B3 b8 = new B3();
                b8.g(R.drawable.icon_72_sbp_blue);
                b8.f(this.context.getString(R.string.label_my_tab_fast_pass));
                b8.h(this.onClickFastPass);
                arrayList2.add(b8);
                B3 b10 = new B3();
                b10.g(R.drawable.icon_72_er_blue);
                b10.f(this.context.getString(R.string.label_my_tab_draw_entry_request));
                b10.h(this.onClickEntryRequest);
                arrayList2.add(b10);
                if (bVar.d()) {
                    B3 b11 = new B3();
                    b11.g(R.drawable.icon_72_mo_blue);
                    b11.f(this.context.getString(R.string.label_mobile_order));
                    b11.h(this.onClickMobileOrder);
                    arrayList2.add(b11);
                }
                B3 b12 = new B3();
                b12.g(R.drawable.icon_restaurant_reserve_01);
                b12.f(this.context.getString(R.string.label_my_tab_reserve_restaurant));
                b12.h(this.onClickRestaurantReservationListener);
                arrayList2.add(b12);
                B3 b13 = new B3();
                b13.g(R.drawable.icon_show_restaurant_reserve_01);
                b13.f(this.context.getString(R.string.label_my_tab_reserve_show_restaurant));
                b13.h(this.onClickShowRestaurantReservationListener);
                arrayList2.add(b13);
                B3 b14 = new B3();
                b14.g(R.drawable.icon_hotel_reserve_01);
                b14.f(this.context.getString(R.string.label_my_tab_reserve_hotel));
                b14.h(this.onClickHotelReservationListener);
                arrayList2.add(b14);
                B3 b15 = new B3();
                b15.g(R.drawable.icon_vacation_package_01);
                b15.f(this.context.getString(R.string.label_my_tab_vacation_package));
                b15.h(this.onClickVpReservationListener);
                arrayList2.add(b15);
                View viewInflate7 = this.layoutInflater.inflate(R.layout.list_item_my_plan_menu, parent, false);
                C1346t.e(viewInflate7, "inflate(...)");
                C c2 = new C(viewInflate7);
                OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerViewF = c2.f();
                C3 c4 = new C3(this.context);
                c4.l(arrayList2);
                olcHorizontalMenuRecyclerViewF.setButtonAdapter(c4);
                return c2;
            case 7:
                View viewInflate8 = this.layoutInflater.inflate(R.layout.list_item_my_plan_count, parent, false);
                C1346t.e(viewInflate8, "inflate(...)");
                return new B(viewInflate8);
            case 8:
                View viewInflate9 = this.layoutInflater.inflate(R.layout.list_item_my_plan, parent, false);
                C1346t.e(viewInflate9, "inflate(...)");
                final D d2 = new D(viewInflate9);
                d2.f().setOnClickView(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.G
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1179i0.q0(this.a, d2);
                    }
                });
                d2.f().setOnClickAction(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.S
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1179i0.r0(this.a, d2);
                    }
                });
                return d2;
            case 9:
                View viewInflate10 = this.layoutInflater.inflate(R.layout.list_item_my_plan_invalid_title, parent, false);
                C1346t.e(viewInflate10, "inflate(...)");
                return new C1193l(viewInflate10);
            case 10:
                View viewInflate11 = this.layoutInflater.inflate(R.layout.list_item_my_plan, parent, false);
                C1346t.e(viewInflate11, "inflate(...)");
                final C1198m c1198m = new C1198m(viewInflate11);
                c1198m.f().setOnClickView(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.a0
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1179i0.s0(this.a, c1198m);
                    }
                });
                c1198m.f().setOnClickAction(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.b0
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1179i0.t0(this.a, c1198m);
                    }
                });
                return c1198m;
            case 11:
                View viewInflate12 = this.layoutInflater.inflate(R.layout.list_item_smart_check_in, parent, false);
                C1346t.e(viewInflate12, "inflate(...)");
                return new G3(viewInflate12);
            case 12:
                A a = new A(parent);
                Button buttonPhotoKey = a.f().x;
                C1346t.e(buttonPhotoKey, "buttonPhotoKey");
                buttonPhotoKey.setOnClickListener(new ViewOnClickListenerC1270a0(buttonPhotoKey, this.onClickPhotoKey));
                Button buttonPhotoMap = a.f().y;
                C1346t.e(buttonPhotoMap, "buttonPhotoMap");
                buttonPhotoMap.setOnClickListener(new ViewOnClickListenerC1270a0(buttonPhotoMap, this.onClickPhotoMap));
                CardView photoCard = a.f().F;
                C1346t.e(photoCard, "photoCard");
                photoCard.setOnClickListener(new ViewOnClickListenerC1270a0(photoCard, this.onClickPhotoCard));
                return a;
            case 13:
                View viewInflate13 = this.layoutInflater.inflate(R.layout.list_item_my_spot_light, parent, false);
                C1346t.e(viewInflate13, "inflate(...)");
                return new C1189k0(viewInflate13);
            case 14:
                return new C1247w(parent);
            case 15:
                r rVar = new r(parent);
                rVar.f().w.setOnClickView(this.onClickExperienceShareGroup);
                return rVar;
            default:
                throw new IllegalArgumentException("not support view_type:" + viewType);
        }
    }

    public void onViewRecycled(RecyclerView.F holder) {
        TicketListView ticketListViewF;
        C1346t.f(holder, "holder");
        v4 v4Var = holder instanceof v4 ? (v4) holder : null;
        if (v4Var == null || (ticketListViewF = v4Var.f()) == null) {
            return;
        }
        ticketListViewF.setTicketGroup(null);
    }

    public final void u0() {
        K(this.allReservations);
    }

    public final void v0() {
        AbstractC1257y.UserInfoItem userInfoItem;
        String avatarAnimationUrl;
        List<AbstractC1257y> listM = M();
        ArrayList arrayList = new ArrayList(C1321q.v(listM, 10));
        for (Object objD : listM) {
            if ((objD instanceof AbstractC1257y.UserInfoItem) && (avatarAnimationUrl = (userInfoItem = (AbstractC1257y.UserInfoItem) objD).getAvatarAnimationUrl()) != null && (!Ua.s.i0(avatarAnimationUrl)) && !userInfoItem.getIsRefreshAvatarIcon()) {
                objD = AbstractC1257y.UserInfoItem.d(userInfoItem, false, false, null, null, null, 0L, true, false, 63, null);
            }
            arrayList.add(objD);
        }
        B0(arrayList);
    }

    public final void w0() {
        AbstractC1257y.UserInfoItem userInfoItem;
        String avatarAnimationUrl;
        List<AbstractC1257y> listM = M();
        ArrayList arrayList = new ArrayList(C1321q.v(listM, 10));
        for (Object objD : listM) {
            if ((objD instanceof AbstractC1257y.UserInfoItem) && (avatarAnimationUrl = (userInfoItem = (AbstractC1257y.UserInfoItem) objD).getAvatarAnimationUrl()) != null && (!Ua.s.i0(avatarAnimationUrl)) && !userInfoItem.getIsReplayEventAnimation()) {
                objD = AbstractC1257y.UserInfoItem.d(userInfoItem, false, false, null, null, null, 0L, false, true, 127, null);
            }
            arrayList.add(objD);
        }
        B0(arrayList);
    }

    public final void x0(List<? extends P7.e> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.allReservations, value)) {
            return;
        }
        this.allReservations = value;
        K(value);
    }

    public final void y0(List<O7.i> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.dataUtilizationList, value)) {
            return;
        }
        this.dataUtilizationList = value;
        j1();
    }

    public final void z0(PartyGroup partyGroup) {
        if (C1346t.a(this.experienceShareGroup, partyGroup)) {
            return;
        }
        this.experienceShareGroup = partyGroup;
        j1();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        AbstractC1257y abstractC1257y = M().get(position);
        if (holder instanceof B4) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.UserInfoItem");
            ((B4) holder).e((AbstractC1257y.UserInfoItem) abstractC1257y);
            return;
        }
        if (holder instanceof C1183j) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.DateSelectItem");
            ((C1183j) holder).e((AbstractC1257y.DateSelectItem) abstractC1257y);
            return;
        }
        if (holder instanceof v4) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.TicketListItem");
            ((v4) holder).e((AbstractC1257y.TicketListItem) abstractC1257y);
            return;
        }
        if (holder instanceof G3) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.SmartCheckInItem");
            ((G3) holder).e((AbstractC1257y.SmartCheckInItem) abstractC1257y);
            return;
        }
        if (holder instanceof C) {
            ((C) holder).e(!this.allReservations.isEmpty());
            return;
        }
        if (holder instanceof B) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.MyPlanCountItem");
            ((B) holder).e((AbstractC1257y.g) abstractC1257y);
            return;
        }
        if (holder instanceof D) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.MyPlanItem");
            ((D) holder).e((AbstractC1257y.h) abstractC1257y);
            return;
        }
        if (holder instanceof C1198m) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.EndedMyPlanItem");
            ((C1198m) holder).e((AbstractC1257y.EndedMyPlanItem) abstractC1257y);
            return;
        }
        if (holder instanceof A) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.MyPhotoItem");
            ((A) holder).h((AbstractC1257y.MyPhotoItem) abstractC1257y);
            return;
        }
        if (holder instanceof C1189k0) {
            Context context = this.context;
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.SpotLightItem");
            ((C1189k0) holder).f(context, (AbstractC1257y.SpotLightItem) abstractC1257y, this.onClickSpotLightListener);
        } else if (holder instanceof C1247w) {
            Context context2 = this.context;
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.DataUtilizationItem");
            ((C1247w) holder).j(context2, (AbstractC1257y.DataUtilizationItem) abstractC1257y, this.onClickDataUtilization);
        } else if (holder instanceof r) {
            C1346t.d(abstractC1257y, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.my.MyItem.ExperienceShareGroupItem");
            ((r) holder).g((AbstractC1257y.ExperienceShareGroupItem) abstractC1257y);
        }
    }
}
