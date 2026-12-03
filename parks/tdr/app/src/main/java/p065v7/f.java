package p065v7;

import L8.o0;
import O7.EnumC0707f;
import O7.EnumC0729v;
import O7.N;
import a8.e;
import android.content.Context;
import android.content.SharedPreferences;
import b8.h;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.U;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import ta.m;
import v8.b;

/* JADX INFO: compiled from: OlcPref.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b'\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0018\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010&\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00102\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R$\u00105\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R$\u00108\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R$\u0010;\u001a\u00020'2\u0006\u0010\t\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010)\"\u0004\b:\u0010+R$\u0010@\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010F\u001a\u00020A2\u0006\u0010\t\u001a\u00020A8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010I\u001a\u00020A2\u0006\u0010\t\u001a\u00020A8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER$\u0010L\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?R$\u0010O\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010=\"\u0004\bN\u0010?R$\u0010U\u001a\u00020P2\u0006\u0010\t\u001a\u00020P8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010X\u001a\u00020P2\u0006\u0010\t\u001a\u00020P8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR$\u0010[\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010%R$\u0010^\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010=\"\u0004\b]\u0010?R(\u0010a\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010=\"\u0004\b`\u0010?R$\u0010g\u001a\u00020b2\u0006\u0010\t\u001a\u00020b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010j\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010#\"\u0004\bi\u0010%R$\u0010m\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010#\"\u0004\bl\u0010%R$\u0010p\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010#\"\u0004\bo\u0010%R$\u0010s\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u0010#\"\u0004\br\u0010%R$\u0010v\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010#\"\u0004\bu\u0010%R$\u0010y\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010#\"\u0004\bx\u0010%R$\u0010|\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010#\"\u0004\b{\u0010%R$\u0010\u007f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010#\"\u0004\b~\u0010%R'\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010#\"\u0005\b\u0081\u0001\u0010%R+\u0010\u0088\u0001\u001a\u00030\u0083\u00012\u0007\u0010\t\u001a\u00030\u0083\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R+\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010=\"\u0005\b\u008a\u0001\u0010?R7\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R7\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u008e\u0001\"\u0006\b\u0093\u0001\u0010\u0090\u0001R7\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0001\u0010\u008e\u0001\"\u0006\b\u0096\u0001\u0010\u0090\u0001R7\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u008e\u0001\"\u0006\b\u0099\u0001\u0010\u0090\u0001R7\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009b\u0001\u0010\u008e\u0001\"\u0006\b\u009c\u0001\u0010\u0090\u0001R'\u0010 \u0001\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009e\u0001\u0010=\"\u0005\b\u009f\u0001\u0010?R+\u0010¦\u0001\u001a\u00030¡\u00012\u0007\u0010\t\u001a\u00030¡\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R9\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030¨\u00010§\u00012\u000e\u0010\t\u001a\n\u0012\u0005\u0012\u00030¨\u00010§\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R'\u0010°\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010#\"\u0005\b¯\u0001\u0010%R'\u0010³\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b±\u0001\u0010#\"\u0005\b²\u0001\u0010%R+\u0010¶\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b´\u0001\u0010=\"\u0005\bµ\u0001\u0010?R'\u0010¹\u0001\u001a\u00020P2\u0006\u0010\t\u001a\u00020P8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b·\u0001\u0010R\"\u0005\b¸\u0001\u0010TR'\u0010¼\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bº\u0001\u0010#\"\u0005\b»\u0001\u0010%R'\u0010¿\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b½\u0001\u0010#\"\u0005\b¾\u0001\u0010%R'\u0010Â\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÀ\u0001\u0010#\"\u0005\bÁ\u0001\u0010%R+\u0010Å\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÃ\u0001\u0010=\"\u0005\bÄ\u0001\u0010?R'\u0010È\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÆ\u0001\u0010#\"\u0005\bÇ\u0001\u0010%R*\u0010Ê\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u001b\u0010=\"\u0005\bÉ\u0001\u0010?R2\u0010Î\u0001\u001a\u00030\u0083\u00012\u0007\u0010\t\u001a\u00030\u0083\u00018F@FX\u0086\u000e¢\u0006\u0017\u0012\u0005\bÍ\u0001\u0010\u0003\u001a\u0006\bË\u0001\u0010\u0085\u0001\"\u0006\bÌ\u0001\u0010\u0087\u0001R.\u0010Ò\u0001\u001a\u00020P2\u0006\u0010\t\u001a\u00020P8F@FX\u0086\u000e¢\u0006\u0015\u0012\u0005\bÑ\u0001\u0010\u0003\u001a\u0005\bÏ\u0001\u0010R\"\u0005\bÐ\u0001\u0010TR.\u0010Ö\u0001\u001a\u00020P2\u0006\u0010\t\u001a\u00020P8F@FX\u0086\u000e¢\u0006\u0015\u0012\u0005\bÕ\u0001\u0010\u0003\u001a\u0005\bÓ\u0001\u0010R\"\u0005\bÔ\u0001\u0010TR7\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b×\u0001\u0010\u008e\u0001\"\u0006\bØ\u0001\u0010\u0090\u0001R+\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÚ\u0001\u0010=\"\u0005\bÛ\u0001\u0010?R+\u0010ß\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÝ\u0001\u0010=\"\u0005\bÞ\u0001\u0010?R+\u0010å\u0001\u001a\u00030à\u00012\u0007\u0010\t\u001a\u00030à\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R+\u0010è\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bæ\u0001\u0010=\"\u0005\bç\u0001\u0010?R+\u0010ë\u0001\u001a\u00030\u0083\u00012\u0007\u0010\t\u001a\u00030\u0083\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bé\u0001\u0010\u0085\u0001\"\u0006\bê\u0001\u0010\u0087\u0001R'\u0010î\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bì\u0001\u0010#\"\u0005\bí\u0001\u0010%R'\u0010ñ\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bï\u0001\u0010#\"\u0005\bð\u0001\u0010%R'\u0010ô\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bò\u0001\u0010#\"\u0005\bó\u0001\u0010%R+\u0010÷\u0001\u001a\u00030\u0083\u00012\u0007\u0010\t\u001a\u00030\u0083\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bõ\u0001\u0010\u0085\u0001\"\u0006\bö\u0001\u0010\u0087\u0001R+\u0010ú\u0001\u001a\u00030\u0083\u00012\u0007\u0010\t\u001a\u00030\u0083\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010\u0085\u0001\"\u0006\bù\u0001\u0010\u0087\u0001R'\u0010ý\u0001\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bû\u0001\u0010#\"\u0005\bü\u0001\u0010%R'\u0010\u0080\u0002\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bþ\u0001\u0010#\"\u0005\bÿ\u0001\u0010%R+\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0002\u0010=\"\u0005\b\u0082\u0002\u0010?R7\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00012\r\u0010\t\u001a\t\u0012\u0004\u0012\u00020\u00040\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0002\u0010\u008e\u0001\"\u0006\b\u0085\u0002\u0010\u0090\u0001¨\u0006\u0087\u0002"}, d2 = {"Lv7/f;", "", "<init>", "()V", "", "key", "", "W", "(Ljava/lang/String;)Z", "value", "Lza/G;", "u1", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "b0", "(Landroid/content/Context;)V", "LO7/v;", "hotelCode", "LO7/f;", "buildingCode", "isVip", "l0", "(LO7/v;LO7/f;Z)Z", "v1", "(LO7/v;LO7/f;ZZ)V", "Landroid/content/SharedPreferences;", "b", "Landroid/content/SharedPreferences;", "S", "()Landroid/content/SharedPreferences;", "l1", "(Landroid/content/SharedPreferences;)V", "sharedPreferences", "U", "()Z", "n1", "(Z)V", "shouldShowTutorial", "LO7/N;", "E", "()LO7/N;", "Y0", "(LO7/N;)V", "parkSelectedInPlayList", "B", "V0", "parkSelectedInEatList", "A", "U0", "parkSelectedInBuyList", "C", "W0", "parkSelectedInOtherList", "F", "Z0", "parkSelectedInPlayTabContent", "D", "X0", "parkSelectedInPhotoList", "V", "()Ljava/lang/String;", "o1", "(Ljava/lang/String;)V", "signedCookies", "", "N", "()J", "i1", "(J)V", "requestedAt", "t", "M0", "mapRequestedAt", "r", "K0", "loginId", "l", "E0", "encryptedRealmKey", "", "y", "()I", "S0", "(I)V", "nextPlansRequestCode", "x", "R0", "nextFastPassRequestCode", "z", "T0", "openedNewsList", "s", "L0", "mapImageDateTime", "L", "f1", "receivedTicketKey", "Lta/m;", "Z", "()Lta/m;", "E1", "(Lta/m;)V", "ticketVisitedType", "g0", "p1", "isSmartKeyAnimDownloadedDAH", "n0", "x1", "isSmartKeyVipAnimDownloadedDAH", "h0", "q1", "isSmartKeyAnimDownloadedDHM", "o0", "y1", "isSmartKeyVipAnimDownloadedDHM", "j0", "s1", "isSmartKeyAnimDownloadedTDH", "q0", "A1", "isSmartKeyVipAnimDownloadedTDH", "k0", "t1", "isSmartKeyAnimDownloadedTSH", "i0", "r1", "isSmartKeyAnimDownloadedFSH", "p0", "z1", "isSmartKeyVipAnimDownloadedFSH", "Ljava/util/Date;", "q", "()Ljava/util/Date;", "J0", "(Ljava/util/Date;)V", "latestAdmissionDate", "j", "B0", "deviceToken", "", "m", "()Ljava/util/List;", "F0", "(Ljava/util/List;)V", "entryRequestSelectedTickets", "o", "H0", "fastpassSelectedTickets", "I", "c1", "premierAccessSelectedTickets", "J", "d1", "priorityPassSelectedTickets", "v", "O0", "mobileOrderSelectedTickets", "a0", "F1", "tpsSelectedTicket", "La8/e;", "a", "()La8/e;", "s0", "(La8/e;)V", "dayNight", "", "LL8/o0;", "X", "()Ljava/util/Set;", "B1", "(Ljava/util/Set;)V", "takeOverFlagSet", "T", "m1", "shouldShowPhotoTutorial", "c", "u0", "deepLinkLogin", "n", "G0", "experienceShareGroupInvitationCode", "p", "I0", "futureMultiAssignPromotionRequestCode", "f", "x0", "deepLinkShowPhotoKeyCard", "g", "y0", "deepLinkShowPhotoMap", "h", "z0", "deepLinkShowRideShotScan", "O", "j1", "ridePhotoNumber", "i", "A0", "deepLinkShowTicketPurchase", "t0", "deepLinkBraze", "P", "setSalesforceMeasuredDate", "getSalesforceMeasuredDate$annotations", "salesforceMeasuredDate", "Q", "setSalesforceTdlTransmissionCount", "getSalesforceTdlTransmissionCount$annotations", "salesforceTdlTransmissionCount", "R", "setSalesforceTdsTransmissionCount", "getSalesforceTdsTransmissionCount$annotations", "salesforceTdsTransmissionCount", "H", "b1", "photoPendingPaymentExclusionTokens", "e", "w0", "deepLinkRestaurantFacilityCode", "d", "v0", "deepLinkMobileOrderId", "Lb8/h;", "w", "()Lb8/h;", "P0", "(Lb8/h;)V", "mobileOrderStatus", "u", "N0", "mobileOrderAddOrderId", "K", "e1", "radioNodeBluetoothPromotionDialogDisplayedDate", "c0", "C0", "isDisplayedRadioNodeBluetoothPermissionDialog", "f0", "k1", "isSelectedDateChangedWhenBackToMyTab", "r0", "D1", "isTicketAddedByQRScan", "Y", "C1", "tds25TakeOverViewedDay", "M", "h1", "requestScheduleExactAlarmsDate", "e0", "g1", "isRequestScheduleExactAlarms", "d0", "Q0", "isMobileOrderStoreLoading", "G", "a1", "photoKeyQrCode", "k", "D0", "downloadedAvatarAnimationUrlSet", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static SharedPreferences sharedPreferences;

    /* JADX INFO: compiled from: OlcPref.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EnumC0707f.values().length];
            try {
                iArr[EnumC0707f.DISCOVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0707f.WISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[EnumC0729v.values().length];
            try {
                iArr2[EnumC0729v.DAH.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC0729v.DHM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC0729v.TDH.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC0729v.TSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC0729v.DCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC0729v.FSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    private f() {
    }

    private final boolean W(String key) {
        return S().getBoolean(key, false);
    }

    private static final boolean m0(EnumC0707f enumC0707f) {
        int i = enumC0707f == null ? -1 : a.a[enumC0707f.ordinal()];
        if (i == 1) {
            return a.W("is_smart_key_animation_downloaded_dch_discover");
        }
        if (i != 2) {
            return false;
        }
        return a.W("is_smart_key_animation_downloaded_dch_wish");
    }

    private final void u1(String key, boolean value) {
        S().edit().putBoolean(key, value).apply();
    }

    private static final void w1(EnumC0707f enumC0707f, boolean z) {
        int i = enumC0707f == null ? -1 : a.a[enumC0707f.ordinal()];
        if (i == 1) {
            a.u1("is_smart_key_animation_downloaded_dch_discover", z);
        } else {
            if (i != 2) {
                return;
            }
            a.u1("is_smart_key_animation_downloaded_dch_wish", z);
        }
    }

    public final N A() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_buy_list", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                return n2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void A0(boolean z) {
        S().edit().putBoolean("key_deeplink_show_ticket_purchase", z).apply();
    }

    public final void A1(boolean z) {
        S().edit().putBoolean("is_smart_key_vip_animation_downloaded_tdh", z).apply();
    }

    public final N B() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_eat_list", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                return n2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void B0(String str) {
        S().edit().putString("key_device_token", str).apply();
    }

    public final void B1(Set<o0> set) {
        t.f(set, "value");
        SharedPreferences.Editor editorEdit = S().edit();
        ArrayList arrayList = new ArrayList(q.v(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((o0) it.next()).name());
        }
        editorEdit.putStringSet("key_takeover_flag", q.f1(arrayList)).apply();
    }

    public final N C() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_other_list", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                return n2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void C0(boolean z) {
        S().edit().putBoolean("key_displayed_radio_node_bluetooth_permission_dialog", z).apply();
    }

    public final void C1(Date date) {
        t.f(date, "value");
        SharedPreferences.Editor editorEdit = S().edit();
        editorEdit.putLong("key_tds25_takeover_viewed_day", date.getTime());
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034 A[RETURN] */
    public final N D() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_photo_list", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                if (n2 == null) {
                    return N.TDL;
                }
                return n2;
            }
        }
        n2 = null;
        if (n2 == null) {
            return N.TDL;
        }
        return n2;
    }

    public final void D0(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_downloaded_avatar_animation_url_set", q.g1(list)).apply();
    }

    public final void D1(boolean z) {
        S().edit().putBoolean("key_is_ticket_added_by_qr_scan", z).apply();
    }

    public final N E() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_play_list", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                return n2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void E0(String str) {
        t.f(str, "value");
        S().edit().putString("key_encrypted_realm_key", str).apply();
    }

    public final void E1(m mVar) {
        t.f(mVar, "value");
        S().edit().putString("ticket_visited_type", mVar.b()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034 A[RETURN] */
    public final N F() {
        SharedPreferences sharedPreferencesS = S();
        N n = N.TDL;
        String string = sharedPreferencesS.getString("selected_park_play_tab", n.getValue());
        if (string == null) {
            string = n.getValue();
        }
        for (N n2 : N.values()) {
            if (t.a(n2.getValue(), string)) {
                if (n2 == null) {
                    return N.TDL;
                }
                return n2;
            }
        }
        n2 = null;
        if (n2 == null) {
            return N.TDL;
        }
        return n2;
    }

    public final void F0(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_selected_lot_show_tickets", q.g1(list)).apply();
    }

    public final void F1(String str) {
        t.f(str, "value");
        S().edit().putString("key_selected_tps_ticket", str).apply();
    }

    public final String G() {
        return S().getString("key_photo_key_qr_code", null);
    }

    public final void G0(String str) {
        S().edit().putString("experience_share_group_invitation_deep_link", str).apply();
    }

    public final List<String> H() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_photo_pending_payment_exclusion_tokens", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final void H0(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_selected_fastpass_tickets", q.g1(list)).apply();
    }

    public final List<String> I() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_selected_premier_access_tickets", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final void I0(int i) {
        S().edit().putInt("key_future_multi_assign_promotion_request_code", i).apply();
    }

    public final List<String> J() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_selected_priority_pass_tickets", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final void J0(Date date) {
        t.f(date, "value");
        S().edit().putLong("key_latest_admission_date", date.getTime()).apply();
    }

    public final Date K() {
        return new Date(S().getLong("key_radio_node_bluetooth_promotion_dialog_displayed_date", 0L));
    }

    public final void K0(String str) {
        t.f(str, "value");
        S().edit().putString("login_id", str).apply();
    }

    public final String L() {
        return S().getString("received_ticket_deep_link_key", null);
    }

    public final void L0(String str) {
        t.f(str, "value");
        S().edit().putString("map_image_date_time", str).apply();
    }

    public final Date M() {
        return new Date(S().getLong("key_request_schedule_exact_alarms_date", 0L));
    }

    public final void M0(long j) {
        S().edit().putLong("map_requested_at", j).apply();
    }

    public final long N() {
        return S().getLong("requested_at", 0L);
    }

    public final void N0(String str) {
        S().edit().putString("key_mobile_order_add_order_id", str).apply();
    }

    public final String O() {
        return S().getString("key_ride_photo_number", null);
    }

    public final void O0(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_selected_mobile_order_tickets", q.g1(list)).apply();
    }

    public final Date P() {
        return new Date(S().getLong("key_salesforce_measure_date", 0L));
    }

    public final void P0(h hVar) {
        t.f(hVar, "value");
        S().edit().putInt("key_mobile_order_order_status", hVar.ordinal()).apply();
    }

    public final int Q() {
        return S().getInt("key_salesforce_tdl_transmission_count", 0);
    }

    public final void Q0(boolean z) {
        S().edit().putBoolean("key_is_mobile_order_store_loading", z).apply();
    }

    public final int R() {
        return S().getInt("key_salesforce_tds_transmission_count", 0);
    }

    public final void R0(int i) {
        S().edit().putInt("key_next_fast_pass_request_code", i).apply();
    }

    public final SharedPreferences S() {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        t.w("sharedPreferences");
        return null;
    }

    public final void S0(int i) {
        S().edit().putInt("key_next_plans_request_code", i).apply();
    }

    public final boolean T() {
        return S().getBoolean("key_should_show_photo_tutorial", true);
    }

    public final void T0(boolean z) {
        S().edit().putBoolean("key_opened_news_list", z).apply();
    }

    public final boolean U() {
        return S().getBoolean("key_should_show_tutorial", true);
    }

    public final void U0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_buy_list", n.getValue()).apply();
    }

    public final String V() {
        String string = S().getString("singed_cookies", "");
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public final void V0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_eat_list", n.getValue()).apply();
    }

    public final void W0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_other_list", n.getValue()).apply();
    }

    public final Set<o0> X() {
        Enum r9;
        Set<String> stringSet = S().getStringSet("key_takeover_flag", U.d());
        if (stringSet == null) {
            stringSet = U.d();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Enum[] enumArrValues = o0.values();
            int length = enumArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r9 = null;
                    break;
                }
                r9 = enumArrValues[i];
                if (t.a(r9.name(), str)) {
                    break;
                }
                i++;
            }
            if (r9 != null) {
                arrayList.add(r9);
            }
        }
        return q.f1(arrayList);
    }

    public final void X0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_photo_list", n.getValue()).apply();
    }

    public final Date Y() {
        return new Date(S().getLong("key_tds25_takeover_viewed_day", 0L));
    }

    public final void Y0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_play_list", n.getValue()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x002e A[RETURN] */
    public final m Z() {
        String string = S().getString("ticket_visited_type", m.b.b());
        for (m mVar : m.values()) {
            if (t.a(mVar.b(), string)) {
                if (mVar == null) {
                    return m.b;
                }
                return mVar;
            }
        }
        mVar = null;
        if (mVar == null) {
            return m.b;
        }
        return mVar;
    }

    public final void Z0(N n) {
        t.f(n, "value");
        S().edit().putString("selected_park_play_tab", n.getValue()).apply();
    }

    public final e a() {
        String string = S().getString("key_day_night", e.DAY.getValue());
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        for (e eVar : e.values()) {
            if (t.a(eVar.getValue(), string)) {
                return eVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final String a0() {
        String string = S().getString("key_selected_tps_ticket", "");
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public final void a1(String str) {
        S().edit().putString("key_photo_key_qr_code", str).apply();
    }

    public final String b() {
        return S().getString("key_deeplink_braze", null);
    }

    public final void b0(Context context) {
        t.f(context, "context");
        l1(context.getSharedPreferences("olc_pref", 0));
    }

    public final void b1(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_photo_pending_payment_exclusion_tokens", q.g1(list)).apply();
    }

    public final boolean c() {
        return S().getBoolean("key_deeplink_login", false);
    }

    public final boolean c0() {
        return S().getBoolean("key_displayed_radio_node_bluetooth_permission_dialog", false);
    }

    public final void c1(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_selected_premier_access_tickets", q.g1(list)).apply();
    }

    public final String d() {
        return S().getString("key_deep_link_mobile_order_id", null);
    }

    public final boolean d0() {
        return S().getBoolean("key_is_mobile_order_store_loading", false);
    }

    public final void d1(List<String> list) {
        t.f(list, "value");
        S().edit().putStringSet("key_selected_priority_pass_tickets", q.g1(list)).apply();
    }

    public final String e() {
        return S().getString("key_deep_link_restaurant_facility_code", null);
    }

    public final boolean e0() {
        return S().getBoolean("key_is_request_schedule_exact_alarms", false);
    }

    public final void e1(Date date) {
        t.f(date, "value");
        S().edit().putLong("key_radio_node_bluetooth_promotion_dialog_displayed_date", date.getTime()).apply();
    }

    public final boolean f() {
        return S().getBoolean("key_deeplink_show_photo_key_card", false);
    }

    public final boolean f0() {
        return S().getBoolean("key_is_selected_date_changed_when_back_to_my_tab", false);
    }

    public final void f1(String str) {
        S().edit().putString("received_ticket_deep_link_key", str).apply();
    }

    public final boolean g() {
        return S().getBoolean("key_deeplink_show_photo_map", false);
    }

    public final boolean g0() {
        return S().getBoolean("is_smart_key_animation_downloaded", false);
    }

    public final void g1(boolean z) {
        S().edit().putBoolean("key_is_request_schedule_exact_alarms", z).apply();
    }

    public final boolean h() {
        return S().getBoolean("key_deeplink_show_ride_shot_scan", false);
    }

    public final boolean h0() {
        return S().getBoolean("is_smart_key_animation_downloaded_dhm", false);
    }

    public final void h1(Date date) {
        t.f(date, "value");
        S().edit().putLong("key_request_schedule_exact_alarms_date", date.getTime()).apply();
    }

    public final boolean i() {
        return S().getBoolean("key_deeplink_show_ticket_purchase", false);
    }

    public final boolean i0() {
        return S().getBoolean("is_smart_key_animation_downloaded_fsh", false);
    }

    public final void i1(long j) {
        S().edit().putLong("requested_at", j).apply();
    }

    public final String j() {
        return S().getString("key_device_token", null);
    }

    public final boolean j0() {
        return S().getBoolean("is_smart_key_animation_downloaded_tdh", false);
    }

    public final void j1(String str) {
        S().edit().putString("key_ride_photo_number", str).apply();
    }

    public final List<String> k() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_downloaded_avatar_animation_url_set", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final boolean k0() {
        return S().getBoolean("is_smart_key_animation_downloaded_tsh", false);
    }

    public final void k1(boolean z) {
        S().edit().putBoolean("key_is_selected_date_changed_when_back_to_my_tab", z).apply();
    }

    public final String l() {
        String string = S().getString("key_encrypted_realm_key", "");
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public final boolean l0(EnumC0729v hotelCode, EnumC0707f buildingCode, boolean isVip) {
        switch (hotelCode == null ? -1 : a.b[hotelCode.ordinal()]) {
            case 1:
                return isVip ? n0() : g0();
            case 2:
                return isVip ? o0() : h0();
            case 3:
                return isVip ? q0() : j0();
            case 4:
                return k0();
            case 5:
                return m0(buildingCode);
            case 6:
                return isVip ? p0() : i0();
            default:
                return false;
        }
    }

    public final void l1(SharedPreferences sharedPreferences2) {
        t.f(sharedPreferences2, "<set-?>");
        sharedPreferences = sharedPreferences2;
    }

    public final List<String> m() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_selected_lot_show_tickets", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final void m1(boolean z) {
        S().edit().putBoolean("key_should_show_photo_tutorial", z).apply();
    }

    public final String n() {
        return S().getString("experience_share_group_invitation_deep_link", null);
    }

    public final boolean n0() {
        return S().getBoolean("is_smart_key_vip_animation_downloaded", false);
    }

    public final void n1(boolean z) {
        S().edit().putBoolean("key_should_show_tutorial", z).apply();
    }

    public final List<String> o() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_selected_fastpass_tickets", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final boolean o0() {
        return S().getBoolean("is_smart_key_vip_animation_downloaded_dhm", false);
    }

    public final void o1(String str) {
        t.f(str, "value");
        S().edit().putString("singed_cookies", str).apply();
    }

    public final int p() {
        return S().getInt("key_future_multi_assign_promotion_request_code", 0);
    }

    public final boolean p0() {
        return S().getBoolean("is_smart_key_vip_animation_downloaded_fsh", false);
    }

    public final void p1(boolean z) {
        S().edit().putBoolean("is_smart_key_animation_downloaded", z).apply();
    }

    public final Date q() {
        return new Date(S().getLong("key_latest_admission_date", 0L));
    }

    public final boolean q0() {
        return S().getBoolean("is_smart_key_vip_animation_downloaded_tdh", false);
    }

    public final void q1(boolean z) {
        S().edit().putBoolean("is_smart_key_animation_downloaded_dhm", z).apply();
    }

    public final String r() {
        String string = S().getString("login_id", "");
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public final boolean r0() {
        return S().getBoolean("key_is_ticket_added_by_qr_scan", false);
    }

    public final void r1(boolean z) {
        S().edit().putBoolean("is_smart_key_animation_downloaded_fsh", z).apply();
    }

    public final String s() {
        String string = S().getString("map_image_date_time", b.a.n());
        t.d(string, "null cannot be cast to non-null type kotlin.String");
        return string;
    }

    public final void s0(e eVar) {
        t.f(eVar, "value");
        S().edit().putString("key_day_night", eVar.getValue()).apply();
    }

    public final void s1(boolean z) {
        S().edit().putBoolean("is_smart_key_animation_downloaded_tdh", z).apply();
    }

    public final long t() {
        return S().getLong("map_requested_at", 0L);
    }

    public final void t0(String str) {
        SharedPreferences.Editor editorEdit = S().edit();
        editorEdit.putString("key_deeplink_braze", str);
        editorEdit.apply();
    }

    public final void t1(boolean z) {
        S().edit().putBoolean("is_smart_key_animation_downloaded_tsh", z).apply();
    }

    public final String u() {
        return S().getString("key_mobile_order_add_order_id", null);
    }

    public final void u0(boolean z) {
        S().edit().putBoolean("key_deeplink_login", z).apply();
    }

    public final List<String> v() {
        List<String> listC1;
        Set<String> stringSet = S().getStringSet("key_selected_mobile_order_tickets", U.d());
        return (stringSet == null || (listC1 = q.c1(stringSet)) == null) ? q.k() : listC1;
    }

    public final void v0(String str) {
        S().edit().putString("key_deep_link_mobile_order_id", str).apply();
    }

    public final void v1(EnumC0729v hotelCode, EnumC0707f buildingCode, boolean isVip, boolean value) {
        switch (hotelCode == null ? -1 : a.b[hotelCode.ordinal()]) {
            case 1:
                if (!isVip) {
                    p1(value);
                } else {
                    x1(value);
                }
                break;
            case 2:
                if (!isVip) {
                    q1(value);
                } else {
                    y1(value);
                }
                break;
            case 3:
                if (!isVip) {
                    s1(value);
                } else {
                    A1(value);
                }
                break;
            case 4:
                t1(value);
                break;
            case 5:
                w1(buildingCode, value);
                break;
            case 6:
                if (!isVip) {
                    r1(value);
                } else {
                    z1(value);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[RETURN] */
    public final h w() {
        for (h hVar : h.values()) {
            if (hVar.ordinal() == a.S().getInt("key_mobile_order_order_status", h.NONE.ordinal())) {
                if (hVar == null) {
                    return h.NONE;
                }
                return hVar;
            }
        }
        hVar = null;
        if (hVar == null) {
            return h.NONE;
        }
        return hVar;
    }

    public final void w0(String str) {
        S().edit().putString("key_deep_link_restaurant_facility_code", str).apply();
    }

    public final int x() {
        return S().getInt("key_next_fast_pass_request_code", -1);
    }

    public final void x0(boolean z) {
        S().edit().putBoolean("key_deeplink_show_photo_key_card", z).apply();
    }

    public final void x1(boolean z) {
        S().edit().putBoolean("is_smart_key_vip_animation_downloaded", z).apply();
    }

    public final int y() {
        return S().getInt("key_next_plans_request_code", -1);
    }

    public final void y0(boolean z) {
        S().edit().putBoolean("key_deeplink_show_photo_map", z).apply();
    }

    public final void y1(boolean z) {
        S().edit().putBoolean("is_smart_key_vip_animation_downloaded_dhm", z).apply();
    }

    public final boolean z() {
        return S().getBoolean("key_opened_news_list", false);
    }

    public final void z0(boolean z) {
        S().edit().putBoolean("key_deeplink_show_ride_shot_scan", z).apply();
    }

    public final void z1(boolean z) {
        S().edit().putBoolean("is_smart_key_vip_animation_downloaded_fsh", z).apply();
    }
}
