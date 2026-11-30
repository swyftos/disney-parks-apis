package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.PhoneNumberUtils;
import au.x;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.common.base.m;
import com.google.common.base.v;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wq.a;
import wq.e;
import wq.h;
import wq.i;
import wq.k;
import wq.l;
import xq.f;
import xq.g;
import yq.c;
import yq.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\bK\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 õ\u00012\u00020\u0001:\u0001dB\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ'\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0CH\u0002¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020+¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0000¢\u0006\u0004\bI\u0010JJ/\u0010S\u001a\u00020+2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\u001eH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZJ)\u0010\\\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u001e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\f¢\u0006\u0004\b^\u00102J\u001d\u0010_\u001a\u00020'2\u0006\u0010&\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u001e¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\u0004\ba\u0010bJ\u0015\u0010d\u001a\u00020c2\u0006\u00106\u001a\u00020\f¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u001e2\b\b\u0002\u0010f\u001a\u00020\u001e¢\u0006\u0004\bg\u00105J+\u0010j\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020\f2\u0012\u0010i\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0h\"\u00020\f¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u001e¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\f¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\f¢\u0006\u0004\bp\u0010oJ\r\u0010q\u001a\u00020'¢\u0006\u0004\bq\u0010BJ\r\u0010r\u001a\u00020\f¢\u0006\u0004\br\u0010oJ\r\u0010s\u001a\u00020'¢\u0006\u0004\bs\u0010BJ\u0010\u0010t\u001a\u00020\fHÖ\u0001¢\u0006\u0004\bt\u0010oJ\u0010\u0010u\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\bu\u0010mJ\u001a\u0010x\u001a\u00020'2\b\u0010w\u001a\u0004\u0018\u00010vHÖ\u0003¢\u0006\u0004\bx\u0010yR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R(\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b\u0005\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0007\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R)\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\t\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010o\"\u0006\b\u0095\u0001\u0010\u0096\u0001R&\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0093\u0001\u001a\u0005\b\u0097\u0001\u0010o\"\u0006\b\u0098\u0001\u0010\u0096\u0001R'\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R&\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0093\u0001\u001a\u0005\b\u009e\u0001\u0010o\"\u0006\b\u009f\u0001\u0010\u0096\u0001R'\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R)\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R'\u0010\u0016\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010 \u0001\u001a\u0006\bª\u0001\u0010¢\u0001\"\u0006\b«\u0001\u0010¤\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0093\u0001\u001a\u0005\b¬\u0001\u0010o\"\u0006\b\u00ad\u0001\u0010\u0096\u0001R'\u0010L\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bL\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R'\u0010N\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bN\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R)\u0010P\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bP\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R'\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bR\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001RG\u0010Ä\u0001\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020>0Â\u0001j\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020>`Ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R\u0087\u0001\u0010Í\u0001\u001a`\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ë\u00010Ê\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ë\u0001`Ì\u00010Ê\u0001j/\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ë\u00010Ê\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ë\u0001`Ì\u0001`Ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001RI\u0010Ô\u0001\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ó\u00010Ê\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ó\u0001`Ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Î\u0001\u001a\u0006\bÕ\u0001\u0010Ð\u0001\"\u0006\bÖ\u0001\u0010Ò\u0001RI\u0010Ø\u0001\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030×\u00010Ê\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030×\u0001`Ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Î\u0001\u001a\u0006\bÙ\u0001\u0010Ð\u0001\"\u0006\bÚ\u0001\u0010Ò\u0001R0\u0010Ý\u0001\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ü\u00010:0Û\u00018\u0006¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001R'\u0010á\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bá\u0001\u0010}\u001a\u0005\bâ\u0001\u0010B\"\u0006\bã\u0001\u0010ä\u0001R'\u0010å\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bå\u0001\u0010}\u001a\u0005\bå\u0001\u0010B\"\u0006\bæ\u0001\u0010ä\u0001R(\u0010ç\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010\u0093\u0001\u001a\u0005\bè\u0001\u0010o\"\u0006\bé\u0001\u0010\u0096\u0001R(\u0010ê\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010\u0093\u0001\u001a\u0005\bë\u0001\u0010o\"\u0006\bì\u0001\u0010\u0096\u0001R(\u0010í\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bí\u0001\u0010\u0093\u0001\u001a\u0005\bî\u0001\u0010o\"\u0006\bï\u0001\u0010\u0096\u0001R\u0013\u0010ñ\u0001\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\bð\u0001\u0010BR\u0015\u0010ô\u0001\u001a\u00030ò\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010ó\u0001¨\u0006ö\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lyq/d;", "waitTimesResponse", "Lyq/b;", "waitTime", "", "walkUpDistanceInMeters", "Lcom/disney/wdpro/service/model/Profile;", "profile", "", "requestId", "mealPeriod", "Lwq/a;", "entryPoint", IdentityBridge.CONVERSATION_ID, "", "startTimeForCheckInFlow", "Lyq/c;", "conflictingReservation", "lastUserInteractionMillis", "completionDeepLink", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lyq/d;Lyq/b;Ljava/lang/Float;Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Ljava/lang/String;Lwq/a;Ljava/lang/String;JLyq/c;JLjava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "optionId", "", "requiredGuests", "numAdditionalGuests", "x", "(Ljava/lang/String;II)I", "maxAdditionalGuests", "D", "(Ljava/lang/String;I)I", "sectionId", "", "R", "(Ljava/lang/String;)Z", "maxQuantity", "", "U", "(Ljava/lang/String;I)V", "decrementBy", "h", NotificationCenterActivity.NOTIFICATION_ID, "z", "(Ljava/lang/String;)I", "dynamicVariation", "H", "(I)I", "swid", "Lwq/c;", "d", "(Ljava/lang/String;)Lwq/c;", "", "Lwq/h;", "g", "()Ljava/util/List;", "Lxq/f;", "n", "(Ljava/lang/String;)Lxq/f;", "p0", "()Z", "Lkotlin/Pair;", "k", "()Lkotlin/Pair;", "b", "()V", "copy", "c", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lau/x;", "finderItem", "Lwq/e;", "locationSettingsResponse", "Lwq/k;", "searchDiningReservationResponse", "Lhq/b;", "questionnaireType", "P", "(Lau/x;Lwq/e;Lwq/k;Lhq/b;)V", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lwq/g;", "e", "()Lwq/g;", "maxSum", "r0", "(Ljava/lang/String;ILjava/lang/String;)V", "M", "q0", "(Ljava/lang/String;I)Z", "y", "(Ljava/lang/String;Ljava/lang/String;)I", "Lwq/m;", "a", "(Ljava/lang/String;)Lwq/m;", "partySizeMaxVariation", "E", "", "optionIds", "I", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/Integer;", "l", "()I", "p", "()Ljava/lang/String;", "r", "O", "j", "S", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningItem", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "Z", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "Lyq/d;", "getWaitTimesResponse", "()Lyq/d;", "m0", "(Lyq/d;)V", "Lyq/b;", "getWaitTime", "()Lyq/b;", "k0", "(Lyq/b;)V", "Ljava/lang/Float;", "getWalkUpDistanceInMeters", "()Ljava/lang/Float;", "n0", "(Ljava/lang/Float;)V", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "h0", "(Lcom/disney/wdpro/service/model/Profile;)V", "Ljava/lang/String;", "getRequestId", "i0", "(Ljava/lang/String;)V", "getMealPeriod", "f0", "Lwq/a;", "getEntryPoint", "()Lwq/a;", "setEntryPoint", "(Lwq/a;)V", "getConversationId", "setConversationId", "J", "getStartTimeForCheckInFlow", "()J", "setStartTimeForCheckInFlow", "(J)V", "Lyq/c;", "getConflictingReservation", "()Lyq/c;", "Y", "(Lyq/c;)V", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "setLastUserInteractionMillis", "i", "V", "Lau/x;", "s", "()Lau/x;", "b0", "(Lau/x;)V", "Lwq/e;", "w", "()Lwq/e;", "e0", "(Lwq/e;)V", "Lwq/k;", "getSearchDiningReservationResponse", "()Lwq/k;", "setSearchDiningReservationResponse", "(Lwq/k;)V", "Lhq/b;", "K", "()Lhq/b;", "setQuestionnaireType", "(Lhq/b;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "dynamicSections", "Ljava/util/LinkedHashMap;", "o", "()Ljava/util/LinkedHashMap;", "setDynamicSections", "(Ljava/util/LinkedHashMap;)V", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "multipleSelectionOptions", "Ljava/util/HashMap;", "C", "()Ljava/util/HashMap;", "setMultipleSelectionOptions", "(Ljava/util/HashMap;)V", "Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "dropDownSelections", "m", "setDropDownSelections", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "stepperSelections", "N", "setStepperSelections", "", "Lhq/a;", "sectionDependencies", "Ljava/util/Map;", "L", "()Ljava/util/Map;", "isTextMessageSelected", "T", "setTextMessageSelected", "(Z)V", "isNotificationEnabledFlow", "setNotificationEnabledFlow", "phoneNumber", "getPhoneNumber", "g0", "firstName", "t", "c0", "lastName", "u", "d0", "Q", "isInitialized", "Lwq/i;", "()Lwq/i;", "questionnaireSettings", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInSession.kt\ncom/disney/wdpro/dinecheckin/model/CheckInSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,737:1\n1#2:738\n1#2:850\n774#3:739\n865#3,2:740\n1056#3:742\n1563#3:743\n1634#3,3:744\n774#3:749\n865#3,2:750\n1869#3:752\n1869#3:753\n1761#3,3:754\n1870#3:757\n1870#3:758\n808#3,11:759\n1869#3:770\n1056#3:771\n1870#3:772\n774#3:773\n865#3,2:774\n1869#3:776\n1869#3,2:777\n1870#3:779\n3093#3,5:798\n1869#3,2:803\n1869#3,2:805\n3093#3,5:807\n3093#3,5:812\n1869#3,2:817\n774#3:819\n865#3,2:820\n1869#3,2:822\n1617#3,9:840\n1869#3:849\n1870#3:851\n1626#3:852\n1011#3,2:854\n774#3:856\n865#3,2:857\n3093#3,5:859\n3093#3,5:864\n37#4,2:747\n47#5,9:780\n47#5,9:789\n216#6:824\n126#6:832\n153#6,3:833\n217#6:836\n216#6,2:837\n216#6:839\n217#6:853\n536#7:825\n521#7,6:826\n*S KotlinDebug\n*F\n+ 1 CheckInSession.kt\ncom/disney/wdpro/dinecheckin/model/CheckInSession\n*L\n611#1:850\n160#1:739\n160#1:740,2\n161#1:742\n161#1:743\n161#1:744,3\n170#1:749\n170#1:750,2\n171#1:752\n173#1:753\n177#1:754,3\n173#1:757\n171#1:758\n193#1:759,11\n194#1:770\n195#1:771\n194#1:772\n205#1:773\n205#1:774,2\n206#1:776\n208#1:777,2\n206#1:779\n320#1:798,5\n346#1:803,2\n382#1:805,2\n432#1:807,5\n436#1:812,5\n439#1:817,2\n458#1:819\n458#1:820,2\n463#1:822,2\n611#1:840,9\n611#1:849\n611#1:851\n611#1:852\n624#1:854,2\n663#1:856\n663#1:857,2\n664#1:859,5\n670#1:864,5\n163#1:747,2\n253#1:780,9\n254#1:789,9\n571#1:824\n583#1:832\n583#1:833,3\n571#1:836\n589#1:837,2\n601#1:839\n601#1:853\n577#1:825\n577#1:826,6\n*E\n"})
public final /* data */ class CheckInSession implements KParcelable {
    private String completionDeepLink;
    private c conflictingReservation;
    private String conversationId;
    private DiningItem diningItem;
    private HashMap<String, SingleSelectionWrapper> dropDownSelections;
    private LinkedHashMap<String, f> dynamicSections;
    private a entryPoint;
    public x finderItem;
    private String firstName;
    private boolean isNotificationEnabledFlow;
    private boolean isTextMessageSelected;
    private String lastName;
    private long lastUserInteractionMillis;
    public e locationSettingsResponse;
    private String mealPeriod;
    private HashMap<String, HashMap<String, SelectableOptionWrapper>> multipleSelectionOptions;
    private String phoneNumber;
    private Profile profile;
    private hq.b questionnaireType;
    private String requestId;
    private k searchDiningReservationResponse;
    private final Map<String, List<hq.a>> sectionDependencies;
    private long startTimeForCheckInFlow;
    private HashMap<String, StepperOptionsWrapper> stepperSelections;
    private yq.b waitTime;
    private d waitTimesResponse;
    private Float walkUpDistanceInMeters;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.CheckInSession$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001e\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/CheckInSession$a;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "", "EMPTY_PHONE_NUMBER", "Ljava/lang/String;", "CONVERSATION_ID_PREFIX", "PARTY_MIX_SECTION_ID", "STANDALONE_SECTION_ID", "STANDALONE_SECTION_TYPE", "PARTY_MIX_OPTION_ADULTS", "PARTY_MIX_OPTION_CHILDREN", "PARTY_MIX_OPTION_INFANTS", "SEATING_OPTIONS_SECTION_ID", "ACCESSIBILITY_SECTION_ID", "CONTACT_SECTION_ID", "NOTIFICATION_SECTION_ID", "ALLERGY_SECTION_ID", "", "NOT_VALUE_SET", "J", "GRATUITY_ALWAYS_APPLIES_VALUE", "I", "PARTY_MIX_MAX_VALUE_VARIATION_DEFAULT", "PARTY_MIX_VARIATION_DEFAULT", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CheckInSession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckInSession createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CheckInSession(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CheckInSession[] newArray(int size) {
            return new CheckInSession[size];
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CheckInSession.kt\ncom/disney/wdpro/dinecheckin/model/CheckInSession\n*L\n1#1,328:1\n625#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            f fVar = CheckInSession.this.o().get(((h) t).getSection());
            Integer numValueOf = fVar != null ? Integer.valueOf(fVar.getOrder()) : null;
            f fVar2 = CheckInSession.this.o().get(((h) t2).getSection());
            return ComparisonsKt.compareValues(numValueOf, fVar2 != null ? Integer.valueOf(fVar2.getOrder()) : null);
        }
    }

    public CheckInSession() throws IllegalStateException {
        this(null, null, null, null, null, null, null, null, null, 0L, null, 0L, null, 8191, null);
    }

    private final int D(String optionId, int maxAdditionalGuests) {
        Integer partyMixInfantVariation;
        Integer partyMixChildVariation;
        Integer partyMixAdultVariation;
        int iIntValue = 0;
        if (optionId != null) {
            int iHashCode = optionId.hashCode();
            if (iHashCode != -685303123) {
                if (iHashCode != 1724170783) {
                    if (iHashCode == 1956839961 && optionId.equals("Adults") && (partyMixAdultVariation = w().getPartyMixAdultVariation()) != null) {
                        iIntValue = partyMixAdultVariation.intValue();
                    }
                } else if (optionId.equals("Children") && (partyMixChildVariation = w().getPartyMixChildVariation()) != null) {
                    iIntValue = partyMixChildVariation.intValue();
                }
            } else if (optionId.equals("Infants") && (partyMixInfantVariation = w().getPartyMixInfantVariation()) != null) {
                iIntValue = partyMixInfantVariation.intValue();
            }
        }
        return iIntValue <= -1 ? maxAdditionalGuests : iIntValue;
    }

    public static /* synthetic */ int G(CheckInSession checkInSession, int i, int i2, Object obj) {
        if ((i2 & 1) == 0) {
            return checkInSession.E(i);
        }
        checkInSession.J();
        throw null;
    }

    private final int H(int dynamicVariation) {
        return dynamicVariation <= -1 ? G(this, 0, 1, null) : E(dynamicVariation);
    }

    private final boolean R(String sectionId) {
        Integer numValueOf;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (linkedHashMapA = stepperOptionsWrapper.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
            numValueOf = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        }
        return numValueOf != null && numValueOf.intValue() > 1;
    }

    private final void U(String sectionId, int maxQuantity) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (linkedHashMapA = stepperOptionsWrapper.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
            return;
        }
        for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
            stepperOptionWrapper.h(0);
            stepperOptionWrapper.g(maxQuantity);
        }
    }

    private final wq.c d(String swid) {
        Pair<String, String> pairK = k();
        if (this.questionnaireType == hq.b.CHECK_IN) {
            return new wq.c((String) pairK.getFirst(), (String) pairK.getSecond(), swid, Boolean.valueOf(this.phoneNumber.length() > 0), Boolean.valueOf(p0()), null, null, 96, null);
        }
        return new wq.c((String) pairK.getFirst(), (String) pairK.getSecond(), swid, Boolean.valueOf(this.phoneNumber.length() > 0), Boolean.valueOf(p0()), this.firstName, this.lastName);
    }

    private final List<h> g() {
        f fVarN;
        String sectionName;
        String sectionName2;
        String sectionName3;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, HashMap<String, SelectableOptionWrapper>> entry : this.multipleSelectionOptions.entrySet()) {
            String key = entry.getKey();
            HashMap<String, SelectableOptionWrapper> value = entry.getValue();
            f fVarN2 = n(key);
            if (fVarN2 != null) {
                xq.b bVar = fVarN2 instanceof xq.b ? (xq.b) fVarN2 : null;
                if (bVar == null || (sectionName3 = bVar.getSectionName()) == null) {
                    xq.c cVar = fVarN2 instanceof xq.c ? (xq.c) fVarN2 : null;
                    if (cVar != null) {
                        sectionName3 = cVar.getSectionName();
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, SelectableOptionWrapper> entry2 : value.entrySet()) {
                    if (entry2.getValue().getIsSelected()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    String id = fVarN2.getId();
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new l((String) ((Map.Entry) it.next()).getKey(), null, 2, null));
                    }
                    arrayList.add(new h(id, sectionName3, arrayList2));
                }
            }
        }
        for (Map.Entry<String, SingleSelectionWrapper> entry3 : this.dropDownSelections.entrySet()) {
            String key2 = entry3.getKey();
            SingleSelectionWrapper value2 = entry3.getValue();
            f fVarN3 = n(key2);
            if (fVarN3 != null) {
                xq.a aVar = fVarN3 instanceof xq.a ? (xq.a) fVarN3 : null;
                if (aVar != null && (sectionName2 = aVar.getSectionName()) != null) {
                    arrayList.add(new h(fVarN3.getId(), sectionName2, CollectionsKt.listOf(new l(value2.getSelectedId(), null, 2, null))));
                }
            }
        }
        for (Map.Entry<String, StepperOptionsWrapper> entry4 : this.stepperSelections.entrySet()) {
            String key3 = entry4.getKey();
            StepperOptionsWrapper value3 = entry4.getValue();
            if (!Intrinsics.areEqual(key3, "partyMix") && (fVarN = n(key3)) != null) {
                if (fVarN instanceof g) {
                    sectionName = ((g) fVarN).getSectionName();
                } else if (fVarN instanceof xq.d) {
                    sectionName = fVarN.getId();
                } else if (fVarN instanceof xq.e) {
                    sectionName = ((xq.e) fVarN).getSectionName();
                }
                Collection<StepperOptionWrapper> collectionValues = value3.a().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                ArrayList arrayList3 = new ArrayList();
                for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
                    l lVar = stepperOptionWrapper.getQuantity() > 0 ? new l(stepperOptionWrapper.getOption().getValue(), Integer.valueOf(stepperOptionWrapper.getQuantity())) : null;
                    if (lVar != null) {
                        arrayList3.add(lVar);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.add(new h(fVarN.getId(), sectionName, arrayList3));
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new b());
        }
        return arrayList;
    }

    private final void h(String sectionId, int decrementBy) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        Object next;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (linkedHashMapA = stepperOptionsWrapper.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((StepperOptionWrapper) next).getQuantity() <= 0);
        StepperOptionWrapper stepperOptionWrapper = (StepperOptionWrapper) next;
        if (stepperOptionWrapper != null) {
            stepperOptionWrapper.h(stepperOptionWrapper.getQuantity() - decrementBy);
        }
    }

    private final Pair<String, String> k() {
        boolean zP0 = p0();
        return new Pair<>(zP0 ? gq.k.d(PhoneNumberUtils.stripSeparators(this.phoneNumber), "") : "", zP0 ? gq.k.d(this.phoneNumber, "") : "");
    }

    private final f n(String sectionId) {
        return this.dynamicSections.get(sectionId);
    }

    private final boolean p0() {
        return this.phoneNumber.length() > 0;
    }

    private final int x(String optionId, int requiredGuests, int numAdditionalGuests) {
        return requiredGuests + Integer.min(numAdditionalGuests, D(optionId, numAdditionalGuests));
    }

    private final int z(String id) {
        int iHashCode = id.hashCode();
        if (iHashCode != -685303123) {
            if (iHashCode != 1724170783) {
                if (iHashCode == 1956839961 && id.equals("Adults")) {
                    Integer partyMixAdultVariation = w().getPartyMixAdultVariation();
                    return H(partyMixAdultVariation != null ? partyMixAdultVariation.intValue() : -1);
                }
            } else if (id.equals("Children")) {
                Integer partyMixChildVariation = w().getPartyMixChildVariation();
                return H(partyMixChildVariation != null ? partyMixChildVariation.intValue() : -1);
            }
        } else if (id.equals("Infants")) {
            Integer partyMixInfantVariation = w().getPartyMixInfantVariation();
            return H(partyMixInfantVariation != null ? partyMixInfantVariation.intValue() : -1);
        }
        return G(this, 0, 1, null);
    }

    public final HashMap<String, HashMap<String, SelectableOptionWrapper>> C() {
        return this.multipleSelectionOptions;
    }

    public final int E(int partySizeMaxVariation) {
        PartyMix partyMix;
        if (this.questionnaireType != hq.b.CHECK_IN) {
            J();
            throw null;
        }
        DiningItem diningItem = this.diningItem;
        if (diningItem != null && (partyMix = diningItem.getPartyMix()) != null) {
            partyMix.getNumberOfGuests();
        }
        J();
        throw null;
    }

    public final Integer I(String sectionId, String... optionIds) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(optionIds, "optionIds");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (linkedHashMapA = stepperOptionsWrapper.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (ArraysKt.contains(optionIds, ((StepperOptionWrapper) obj).getOption().getValue())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((StepperOptionWrapper) it.next()).getQuantity();
        }
        return Integer.valueOf(quantity);
    }

    public final i J() {
        if (this.questionnaireType != hq.b.CHECK_IN) {
            w().getWalkupSettings().a();
            return null;
        }
        w().a();
        throw null;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final hq.b getQuestionnaireType() {
        return this.questionnaireType;
    }

    public final Map<String, List<hq.a>> L() {
        return this.sectionDependencies;
    }

    public final int M(String sectionId) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        int quantity = 0;
        if (stepperOptionsWrapper != null && (linkedHashMapA = stepperOptionsWrapper.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    public final HashMap<String, StepperOptionsWrapper> N() {
        return this.stepperSelections;
    }

    public final boolean O() {
        J();
        throw null;
    }

    public final void P(x finderItem, e locationSettingsResponse, k searchDiningReservationResponse, hq.b questionnaireType) {
        PersonName name;
        m lastName;
        PersonName name2;
        m firstName;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(locationSettingsResponse, "locationSettingsResponse");
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        if (this.finderItem == null) {
            b0(finderItem);
        }
        if (this.locationSettingsResponse == null) {
            e0(locationSettingsResponse);
        }
        this.searchDiningReservationResponse = searchDiningReservationResponse;
        this.questionnaireType = questionnaireType;
        Profile profile = this.profile;
        String str = (profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.c();
        if (str == null) {
            str = "";
        }
        this.firstName = str;
        Profile profile2 = this.profile;
        String str2 = (profile2 == null || (name = profile2.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.c();
        this.lastName = str2 != null ? str2 : "";
        J();
        throw null;
    }

    public final boolean Q() {
        return this.finderItem != null;
    }

    public final boolean S() {
        return !v.b(this.phoneNumber);
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final boolean getIsTextMessageSelected() {
        return this.isTextMessageSelected;
    }

    public final void V(String str) {
        this.completionDeepLink = str;
    }

    public final void Y(c cVar) {
        this.conflictingReservation = cVar;
    }

    public final void Z(DiningItem diningItem) {
        this.diningItem = diningItem;
    }

    public final wq.m a(String swid) {
        String facilityId;
        Intrinsics.checkNotNullParameter(swid, "swid");
        if (this.questionnaireType == hq.b.WALK_UP) {
            facilityId = s().getId();
        } else {
            DiningItem diningItem = this.diningItem;
            facilityId = diningItem != null ? diningItem.getFacilityId() : null;
            if (facilityId == null) {
                facilityId = "";
            }
        }
        String str = facilityId;
        Intrinsics.checkNotNull(str);
        DiningItem diningItem2 = this.diningItem;
        String confirmationNumber = diningItem2 != null ? diningItem2.getConfirmationNumber() : null;
        wq.g gVarE = e();
        List<h> listG = g();
        wq.c cVarD = d(swid);
        a aVar = this.entryPoint;
        String str2 = this.requestId;
        c cVar = this.conflictingReservation;
        return new wq.m(str, confirmationNumber, gVarE, listG, cVarD, aVar, str2, cVar != null ? cVar.getConfirmationNumber() : null);
    }

    public final void b() {
        this.diningItem = null;
        this.waitTimesResponse = null;
        this.waitTime = null;
        this.walkUpDistanceInMeters = null;
        this.profile = null;
        this.requestId = "";
        this.mealPeriod = "";
        this.entryPoint = a.MOBILE_APP;
        this.conversationId = "";
        this.startTimeForCheckInFlow = -1L;
        this.conflictingReservation = null;
        this.lastUserInteractionMillis = -1L;
        this.completionDeepLink = null;
        this.dynamicSections = new LinkedHashMap<>();
        this.multipleSelectionOptions = new HashMap<>();
        this.dropDownSelections = new HashMap<>();
        this.stepperSelections = new HashMap<>();
        this.firstName = "";
        this.lastName = "";
    }

    public final void b0(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.finderItem = xVar;
    }

    public final void c(CheckInSession copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        P(copy.s(), copy.w(), copy.searchDiningReservationResponse, copy.questionnaireType);
        this.diningItem = copy.diningItem;
        this.waitTimesResponse = copy.waitTimesResponse;
        this.waitTime = copy.waitTime;
        this.walkUpDistanceInMeters = copy.walkUpDistanceInMeters;
        this.profile = copy.profile;
        this.requestId = copy.requestId;
        this.mealPeriod = copy.mealPeriod;
        this.entryPoint = copy.entryPoint;
        this.conversationId = copy.conversationId;
        this.startTimeForCheckInFlow = copy.startTimeForCheckInFlow;
        this.conflictingReservation = copy.conflictingReservation;
        this.lastUserInteractionMillis = copy.lastUserInteractionMillis;
        this.completionDeepLink = copy.completionDeepLink;
        this.isTextMessageSelected = copy.isTextMessageSelected;
        this.isNotificationEnabledFlow = copy.isNotificationEnabledFlow;
        this.phoneNumber = copy.phoneNumber;
        this.firstName = copy.firstName;
        this.lastName = copy.lastName;
        this.multipleSelectionOptions = copy.multipleSelectionOptions;
        this.dropDownSelections = copy.dropDownSelections;
        this.stepperSelections = copy.stepperSelections;
    }

    public final void c0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void d0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final wq.g e() {
        int quantity;
        StepperOptionWrapper stepperOptionWrapper;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        StepperOptionWrapper stepperOptionWrapper2;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA2;
        StepperOptionWrapper stepperOptionWrapper3;
        StepperOptionWrapper stepperOptionWrapper4;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get("partyMix");
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA3 = stepperOptionsWrapper != null ? stepperOptionsWrapper.a() : null;
        int quantity2 = 0;
        if (linkedHashMapA3 == null || (stepperOptionWrapper4 = linkedHashMapA3.get("Adults")) == null) {
            quantity = (linkedHashMapA3 == null || (stepperOptionWrapper = linkedHashMapA3.get("Guests")) == null) ? 0 : stepperOptionWrapper.getQuantity();
        } else {
            quantity = stepperOptionWrapper4.getQuantity();
        }
        StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get("partyMix");
        int quantity3 = (stepperOptionsWrapper2 == null || (linkedHashMapA2 = stepperOptionsWrapper2.a()) == null || (stepperOptionWrapper3 = linkedHashMapA2.get("Children")) == null) ? 0 : stepperOptionWrapper3.getQuantity();
        StepperOptionsWrapper stepperOptionsWrapper3 = this.stepperSelections.get("partyMix");
        if (stepperOptionsWrapper3 != null && (linkedHashMapA = stepperOptionsWrapper3.a()) != null && (stepperOptionWrapper2 = linkedHashMapA.get("Infants")) != null) {
            quantity2 = stepperOptionWrapper2.getQuantity();
        }
        return new wq.g(quantity, quantity3, quantity2);
    }

    public final void e0(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.locationSettingsResponse = eVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInSession)) {
            return false;
        }
        CheckInSession checkInSession = (CheckInSession) other;
        return Intrinsics.areEqual(this.diningItem, checkInSession.diningItem) && Intrinsics.areEqual(this.waitTimesResponse, checkInSession.waitTimesResponse) && Intrinsics.areEqual(this.waitTime, checkInSession.waitTime) && Intrinsics.areEqual(this.walkUpDistanceInMeters, checkInSession.walkUpDistanceInMeters) && Intrinsics.areEqual(this.profile, checkInSession.profile) && Intrinsics.areEqual(this.requestId, checkInSession.requestId) && Intrinsics.areEqual(this.mealPeriod, checkInSession.mealPeriod) && this.entryPoint == checkInSession.entryPoint && Intrinsics.areEqual(this.conversationId, checkInSession.conversationId) && this.startTimeForCheckInFlow == checkInSession.startTimeForCheckInFlow && Intrinsics.areEqual(this.conflictingReservation, checkInSession.conflictingReservation) && this.lastUserInteractionMillis == checkInSession.lastUserInteractionMillis && Intrinsics.areEqual(this.completionDeepLink, checkInSession.completionDeepLink);
    }

    public final void f0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mealPeriod = str;
    }

    public final void g0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneNumber = str;
    }

    public final void h0(Profile profile) {
        this.profile = profile;
    }

    public int hashCode() {
        DiningItem diningItem = this.diningItem;
        int iHashCode = (diningItem == null ? 0 : diningItem.hashCode()) * 31;
        d dVar = this.waitTimesResponse;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        yq.b bVar = this.waitTime;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Float f = this.walkUpDistanceInMeters;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode5 = (((((((((((iHashCode4 + (profile == null ? 0 : profile.hashCode())) * 31) + this.requestId.hashCode()) * 31) + this.mealPeriod.hashCode()) * 31) + this.entryPoint.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + Long.hashCode(this.startTimeForCheckInFlow)) * 31;
        c cVar = this.conflictingReservation;
        int iHashCode6 = (((iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31) + Long.hashCode(this.lastUserInteractionMillis)) * 31;
        String str = this.completionDeepLink;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    public final void i0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final String j() {
        DiningItem diningItem = this.diningItem;
        String confirmationNumber = diningItem != null ? diningItem.getConfirmationNumber() : null;
        return confirmationNumber == null ? "" : confirmationNumber;
    }

    public final void k0(yq.b bVar) {
        this.waitTime = bVar;
    }

    public final int l() {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get("partyMix");
        int quantity = 0;
        if (stepperOptionsWrapper != null && (linkedHashMapA = stepperOptionsWrapper.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    public final HashMap<String, SingleSelectionWrapper> m() {
        return this.dropDownSelections;
    }

    public final void m0(d dVar) {
        this.waitTimesResponse = dVar;
    }

    public final void n0(Float f) {
        this.walkUpDistanceInMeters = f;
    }

    public final LinkedHashMap<String, f> o() {
        return this.dynamicSections;
    }

    public final String p() {
        String id = s().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    public final boolean q0(String sectionId, int maxSum) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA2;
        Collection<StepperOptionWrapper> collectionValues2;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper != null && (linkedHashMapA = stepperOptionsWrapper.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            int quantity = 0;
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
            int i = maxSum - quantity;
            StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get(sectionId);
            if (stepperOptionsWrapper2 != null && (linkedHashMapA2 = stepperOptionsWrapper2.a()) != null && (collectionValues2 = linkedHashMapA2.values()) != null) {
                for (StepperOptionWrapper stepperOptionWrapper : collectionValues2) {
                    stepperOptionWrapper.g(Math.max(stepperOptionWrapper.getQuantity() + i, 0));
                }
            }
            if (i < 0) {
                if (R(sectionId)) {
                    U(sectionId, maxSum);
                    return true;
                }
                h(sectionId, -i);
                return false;
            }
            if (quantity != 0) {
                return true;
            }
        }
        return false;
    }

    public final String r() {
        String name = s().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final void r0(String sectionId, int maxSum, String optionId) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA2;
        Collection<StepperOptionWrapper> collectionValues2;
        int iD;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA3;
        Collection<StepperOptionWrapper> collectionValues3;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA4;
        Collection<StepperOptionWrapper> collectionValues4;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (linkedHashMapA = stepperOptionsWrapper.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((StepperOptionWrapper) it.next()).getQuantity();
        }
        if (Intrinsics.areEqual(sectionId, "partyMix")) {
            maxSum = G(this, 0, 1, null);
        }
        int i = maxSum - quantity;
        if (this.questionnaireType != hq.b.CHECK_IN || !Intrinsics.areEqual(sectionId, "partyMix")) {
            StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get(sectionId);
            if (stepperOptionsWrapper2 == null || (linkedHashMapA2 = stepperOptionsWrapper2.a()) == null || (collectionValues2 = linkedHashMapA2.values()) == null) {
                return;
            }
            for (StepperOptionWrapper stepperOptionWrapper : collectionValues2) {
                stepperOptionWrapper.g(Math.max(stepperOptionWrapper.getQuantity() + i, 0));
            }
            return;
        }
        int iE = E(0);
        int iG = G(this, 0, 1, null) - iE;
        StepperOptionsWrapper stepperOptionsWrapper3 = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper3 == null || (linkedHashMapA4 = stepperOptionsWrapper3.a()) == null || (collectionValues4 = linkedHashMapA4.values()) == null) {
            iD = 0;
        } else {
            Iterator<T> it2 = collectionValues4.iterator();
            iD = 0;
            while (it2.hasNext()) {
                iD += D(((StepperOptionWrapper) it2.next()).getOption().getValue(), iG);
            }
        }
        int iMin = Integer.min(iG, iD);
        StepperOptionsWrapper stepperOptionsWrapper4 = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper4 == null || (linkedHashMapA3 = stepperOptionsWrapper4.a()) == null || (collectionValues3 = linkedHashMapA3.values()) == null) {
            return;
        }
        for (StepperOptionWrapper stepperOptionWrapper2 : collectionValues3) {
            int iD2 = D(stepperOptionWrapper2.getOption().getValue(), iMin);
            int iX = x(stepperOptionWrapper2.getOption().getValue(), iE, iMin);
            int quantity2 = quantity - stepperOptionWrapper2.getQuantity();
            int iMax = Math.max(iX - quantity2, 0);
            if (quantity2 >= iE) {
                stepperOptionWrapper2.g(Integer.min(iD2, iMax));
            } else {
                stepperOptionWrapper2.g(Integer.min(iX, iMax));
            }
        }
    }

    public final x s() {
        x xVar = this.finderItem;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderItem");
        return null;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public String toString() {
        return "CheckInSession(diningItem=" + this.diningItem + ", waitTimesResponse=" + this.waitTimesResponse + ", waitTime=" + this.waitTime + ", walkUpDistanceInMeters=" + this.walkUpDistanceInMeters + ", profile=" + this.profile + ", requestId=" + this.requestId + ", mealPeriod=" + this.mealPeriod + ", entryPoint=" + this.entryPoint + ", conversationId=" + this.conversationId + ", startTimeForCheckInFlow=" + this.startTimeForCheckInFlow + ", conflictingReservation=" + this.conflictingReservation + ", lastUserInteractionMillis=" + this.lastUserInteractionMillis + ", completionDeepLink=" + this.completionDeepLink + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getLastUserInteractionMillis() {
        return this.lastUserInteractionMillis;
    }

    public final e w() {
        e eVar = this.locationSettingsResponse;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationSettingsResponse");
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.diningItem);
        parcel.writeSerializable(this.waitTimesResponse);
        parcel.writeSerializable(this.waitTime);
        Float f = this.walkUpDistanceInMeters;
        parcel.writeFloat(f != null ? f.floatValue() : -1.0f);
        parcel.writeSerializable(this.profile);
        parcel.writeString(this.requestId);
        parcel.writeString(this.mealPeriod);
        parcel.writeSerializable(this.entryPoint);
        parcel.writeString(this.conversationId);
        parcel.writeLong(this.startTimeForCheckInFlow);
        parcel.writeSerializable(this.conflictingReservation);
        parcel.writeLong(this.lastUserInteractionMillis);
        parcel.writeString(this.completionDeepLink);
        parcel.writeSerializable(s());
        parcel.writeSerializable(w());
        parcel.writeSerializable(this.searchDiningReservationResponse);
        parcel.writeSerializable(this.questionnaireType);
        parcel.writeByte(this.isTextMessageSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNotificationEnabledFlow ? (byte) 1 : (byte) 0);
        gq.i.e(parcel, this.multipleSelectionOptions);
        gq.i.d(parcel, this.dropDownSelections, 0, 2, null);
        gq.i.d(parcel, this.stepperSelections, 0, 2, null);
    }

    public final int y(String sectionId, String optionId) {
        Integer numI;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        int iHashCode = sectionId.hashCode();
        if (iHashCode == -1104998367) {
            if (sectionId.equals("seatingOptions") && (numI = I("partyMix", "Children", "Infants", "Guests")) != null) {
                return numI.intValue();
            }
            return 0;
        }
        if (iHashCode != 1189306774) {
            if (iHashCode == 1417931120 && sectionId.equals("accessibilityOptions")) {
                return l();
            }
        } else if (sectionId.equals("partyMix")) {
            return (this.questionnaireType != hq.b.CHECK_IN || optionId == null) ? G(this, 0, 1, null) : z(optionId);
        }
        return 0;
    }

    public CheckInSession(DiningItem diningItem, d dVar, yq.b bVar, Float f, Profile profile, String str, String str2, a aVar, String str3, long j, c cVar, long j2, String str4) throws IllegalStateException {
        PersonName name;
        m lastName;
        PersonName name2;
        m firstName;
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "mealPeriod");
        Intrinsics.checkNotNullParameter(aVar, "entryPoint");
        Intrinsics.checkNotNullParameter(str3, IdentityBridge.CONVERSATION_ID);
        this.diningItem = diningItem;
        this.waitTimesResponse = dVar;
        this.waitTime = bVar;
        this.walkUpDistanceInMeters = f;
        this.profile = profile;
        this.requestId = str;
        this.mealPeriod = str2;
        this.entryPoint = aVar;
        this.conversationId = str3;
        this.startTimeForCheckInFlow = j;
        this.conflictingReservation = cVar;
        this.lastUserInteractionMillis = j2;
        this.completionDeepLink = str4;
        this.questionnaireType = hq.b.CHECK_IN;
        this.dynamicSections = new LinkedHashMap<>();
        this.multipleSelectionOptions = new HashMap<>();
        this.dropDownSelections = new HashMap<>();
        this.stepperSelections = new HashMap<>();
        this.sectionDependencies = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("partyMix", CollectionsKt.listOf(new hq.a[]{new hq.a("accessibilityOptions", null, false, 6, null), new hq.a("seatingOptions", CollectionsKt.listOf(new String[]{"Children", "Infants", "Guests"}), true)}))});
        this.phoneNumber = "";
        Profile profile2 = this.profile;
        String str5 = null;
        String str6 = (profile2 == null || (name2 = profile2.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.c();
        this.firstName = str6 == null ? "" : str6;
        Profile profile3 = this.profile;
        if (profile3 != null && (name = profile3.getName()) != null && (lastName = name.getLastName()) != null) {
            str5 = (String) lastName.c();
        }
        this.lastName = str5 != null ? str5 : "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckInSession(DiningItem diningItem, d dVar, yq.b bVar, Float f, Profile profile, String str, String str2, a aVar, String str3, long j, c cVar, long j2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) throws IllegalStateException {
        String str5;
        DiningItem diningItem2 = (i & 1) != 0 ? null : diningItem;
        d dVar2 = (i & 2) != 0 ? null : dVar;
        yq.b bVar2 = (i & 4) != 0 ? null : bVar;
        Float f2 = (i & 8) != 0 ? null : f;
        Profile profile2 = (i & 16) != 0 ? null : profile;
        String str6 = (i & 32) != 0 ? "" : str;
        String str7 = (i & 64) == 0 ? str2 : "";
        a aVar2 = (i & Barcode.ITF) != 0 ? a.MOBILE_APP : aVar;
        if ((i & 256) != 0) {
            str5 = "wmdx-" + UUID.randomUUID();
        } else {
            str5 = str3;
        }
        this(diningItem2, dVar2, bVar2, f2, profile2, str6, str7, aVar2, str5, (i & Barcode.UPC_A) != 0 ? -1L : j, (i & Barcode.UPC_E) != 0 ? null : cVar, (i & Barcode.PDF417) == 0 ? j2 : -1L, (i & Barcode.AZTEC) != 0 ? null : str4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckInSession(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        DiningItem serializable = parcel.readSerializable();
        d dVar = (d) parcel.readSerializable();
        yq.b bVar = (yq.b) parcel.readSerializable();
        float f = parcel.readFloat();
        Float fValueOf = f == -1.0f ? null : Float.valueOf(f);
        Profile serializable2 = parcel.readSerializable();
        Profile profile = serializable2 instanceof Profile ? serializable2 : null;
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
        a aVar = (a) serializable3;
        String string3 = parcel.readString();
        string3 = string3 == null ? "" : string3;
        long j = parcel.readLong();
        c cVar = (c) parcel.readSerializable();
        String str = string2;
        String str2 = string3;
        long j2 = parcel.readLong();
        String string4 = parcel.readString();
        this(serializable, dVar, bVar, fValueOf, profile, string, str, aVar, str2, j, cVar, j2, string4 != null ? string4 : "");
        Serializable serializable4 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        b0((x) serializable4);
        Serializable serializable5 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable5, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse");
        e0((e) serializable5);
        Serializable serializable6 = parcel.readSerializable();
        this.searchDiningReservationResponse = serializable6 instanceof k ? (k) serializable6 : null;
        Serializable serializable7 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable7, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.model.QuestionnaireType");
        this.questionnaireType = (hq.b) serializable7;
        this.isTextMessageSelected = parcel.readByte() == 1;
        this.isNotificationEnabledFlow = parcel.readByte() == 1;
        gq.i.a(parcel, this.multipleSelectionOptions);
        HashMap<String, SingleSelectionWrapper> map = this.dropDownSelections;
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string5 = parcel.readString();
            Parcelable parcelable = parcel.readParcelable(SingleSelectionWrapper.class.getClassLoader());
            if (string5 != null && parcelable != null) {
                map.put(string5, (SingleSelectionWrapper) parcelable);
            }
        }
        HashMap<String, StepperOptionsWrapper> map2 = this.stepperSelections;
        int i3 = parcel.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            String string6 = parcel.readString();
            Parcelable parcelable2 = parcel.readParcelable(StepperOptionsWrapper.class.getClassLoader());
            if (string6 != null && parcelable2 != null) {
                map2.put(string6, (StepperOptionsWrapper) parcelable2);
            }
        }
        P(s(), w(), this.searchDiningReservationResponse, this.questionnaireType);
    }
}
