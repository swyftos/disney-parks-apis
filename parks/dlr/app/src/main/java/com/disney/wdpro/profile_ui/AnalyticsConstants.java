package com.disney.wdpro.profile_ui;

import android.net.Uri;
import com.disney.wdpro.profile_ui.utils.PairExtensionsKt;
import com.google.common.collect.q1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\by\n\u0002\u0010'\n\u0000\n\u0002\u0010&\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u008c\u0001\u001a\u00020\u00052\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0007J\u0013\u0010\u008f\u0001\u001a\u00020\u00052\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0007J\u0013\u0010\u0090\u0001\u001a\u00020\u00052\b\u0010\u0091\u0001\u001a\u00030\u008e\u0001H\u0007J)\u0010\u0092\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0081\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0007\u0010\u0095\u0001\u001a\u00020\u0005H\u0007J\u001f\u0010\u0096\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0081\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000RV\u0010~\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0082\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0083\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0084\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0085\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0086\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0087\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0088\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u0089\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u008a\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RW\u0010\u008b\u0001\u001aH\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u0081\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/AnalyticsConstants;", "", "<init>", "()V", "ALERT_MESSAGE", "", "ALERT_TITLE", "LINK_CATEGORY", "ADD_PAYMENT_TYPE", "PAYMENT_METHOD", "PAGE_DETAIL_NAME", "ENTITY_TYPE", "FINDER_VIEW_TYPE", "ONE_SOURCE_ID", "LOCATION", "MAP_ZOOM_LEVEL", "VIEW_TYPE", "PAGE_DETAIL_LAT", "PAGE_DETAIL_LONG", "CAMPAIGN_APP_LAUNCH", "CAMPAIGN", "DEEP_LINKING_CAMPAIGN", "DEEP_LINKING_CAMPAIGN_PREFIX", "PRIMARY_AFFILIATIONS", "PRIMARY_PASS_TYPE", "LINK_AFFILIATIONS", "LINK_PASS_TYPE", "ASSETID", "AFFILIATIONS", "REMINDERS", "ALERTS", "ACCOUNT_LINK_CATEGORY", "REG_LINK_CATEGORY", "FINDER_LINK_CATEGORY", "DASHBOARD_LINK_CATEGORY", "SIGN_IN_LINK_CATEGORY", "WELCOME_LINK_CATEGORY", "ABOUT_LINK_CATEGORY", "PW_LOCKOUT_LINK_CATEGORY", "PW_SECURITY_LOCKOUT_LINK_CATEGORY", "PROFILE_LINK_CATEGORY", "COMMUNICATION_PREF_LINK_CATEGORY", "PAYMENT_TYPE_SCAN", "PAYMENT_TYPE_MANUAL", "MEMBERSHIPS_AND_PASSES_NONE_DATA", "PROFILE_ALERT_TITLE", "CONTACT_OPIN", "PAYMENT_METHOD_INFORMATION", "LOGIN_TYPE", "LOGIN_COUNT", "LOGIN_FAIL_COUNT", "LOGIN_APP", "GUEST_SWID", "PW_SHOWN", "TOUCH_ID_ENABLED", "SERVICE_ERROR", "EMAIL_SENT", "STATE_PROFILE", "STATE_ADD_PAYMENT_METHOD", "STATE_EDIT_PAYMENT_METHOD", "STATE_AVATAR_CHANGE_CHARACTER", "STATE_ADD_PAYMENT_METHOD_CONFIRMATION", "STATE_EDIT_PAYMENT_METHOD_CONFIRMATION", "STATE_CONTENT_FINDER", "STATE_PW_LOCKOUT", "STATE_MEMBERSHIPS_AND_PASSES", "STATE_RESET_PW_DUE_SECURITY_EVENT", "STATE_CREATE_ACCOUNT", "STATE_WELCOMEBACK", "CONTENT_DASHBOARD", "CREATE_ACCOUNT", "CONFIRMATION_ACCOUNT", "ACCOUNT_CONTACT_OPTION", "ACTION_SELECT_CHARACTER", "ACTION_ADD_PAYMENT", "ACTION_EDIT_PAYMENT", "ACTION_COUNTRY_DROP_DOWN", "ACTION_STATE_DROP_DOWN", "ACTION_COUNTRY_CODE_DROP_DOWN", "ACTION_COUNTRY", "ACTION_DISMISS", "ACTION_SIGN_OUT", "ACTION_CHANGE_AVATAR", "ACTION_EDIT_ACCOUNT_SETTINGS", "ACTION_MAGICBANDS_AND_CARDS", "ACTION_EDIT_COMMUNICATION_PREF", "ACTION_EDIT_PAYMENT_METHOD", "ACTION_EDIT_MEMBERSHIPS_AND_PASSES", "ACTION_EDIT_CREDIT_CARD", "ACTION_DELETE_CREDIT_CARD", "ACTION_REPLACE_PAYMENT", "ACTION_ADD_PAYMENT_MANUAL", "ACTION_ADD_CREDIT_CARD", "ACTION_ADD_PAYMENT_SCAN", "ACTION_USER_ALERT", "ACTION_USER_CALL", "ACTION_SIGN_IN_COMPLETE", "ACTION_SIGN_IN_UNSUCCESSFUL", "ACTION_SIGN_IN_COMPLETE_FAIL", "ACTION_CREATE_ACCOUNT_TERMS_OF_USE", "ACTION_CREATE_ACCOUNT_MARKETING_OPT", "ACTION_CREATE_ACCOUNT_TERMS_CONDITIONS", "ACTION_CREATE_ACCOUNT_SUBMIT", "ACTION_PRIVACY_POLICY", "PRIVACY_POLICY_DOMAIN", "ACTION_LINK_MEP", "ACTION_LINK_MEP_OPEN", "ACTION_LINK_MEP_CANCEL", "ACTION_LINK_AP", "ACTION_LINK_AP_OPEN", "ACTION_LINK_AP_CANCEL", "DETAIL_REFURB", "DETAIL_WAITTIME", "LOGIN_TYPE_MANUAL", "LOGIN_TYPE_FINGERPRINT", "APP_WDW", "APP_DLR", "APP_SDP", "APP_ID_WDW", "APP_ID_DLR", "APP_ID_SDP", "CONTEXT_VALUE_TWO", "CONTEXT_VALUE_ONE", "CONTEXT_VALUE_ZERO", "CREATE_ACCOUNT_TERMS_CONDITIONS", "ACTION_SCROLL_CHARACTER", "ACCOUNT_LINK_CATEGORY_CONTEXT_ENTRY", "", "kotlin.jvm.PlatformType", "", "PROFILE_LINK_CATEGORY_CONTEXT_ENTRY", "REG_LINK_CATEGORY_CONTEXT_ENTRY", "FINDER_LINK_CATEGORY_CONTEXT_ENTRY", "DASHBOARD_LINK_CATEGORY_CONTEXT_ENTRY", "SIGN_IN_LINK_CATEGORY_CONTEXT_ENTRY", "WELCOME_LINK_CATEGORY_CONTEXT_ENTRY", "ABOUT_LINK_CATEGORY_CONTEXT_ENTRY", "PW_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY", "PW_SECURITY_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY", "USER_ALERT_TITLE_MESSAGE_ENTRY", "getPaymentTypeAsString", "value", "", "getBooleanAsString", "getFinderViewTypeAsString", "isListView", "getEntryFromDeepLinking", "deepLinkData", "Landroid/net/Uri;", "defaultValue", "createLinkCategoryMap", "linkCategory", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsConstants {

    @NotNull
    public static final String ACCOUNT_CONTACT_OPTION = "contact.option";

    @NotNull
    public static final String ACTION_ADD_CREDIT_CARD = "AddCreditCard";

    @NotNull
    public static final String ACTION_ADD_PAYMENT = "AddPayment_Save";

    @NotNull
    public static final String ACTION_ADD_PAYMENT_MANUAL = "AddPayment_Manual";

    @NotNull
    public static final String ACTION_ADD_PAYMENT_SCAN = "AddPayment_Scan";

    @NotNull
    public static final String ACTION_CHANGE_AVATAR = "ChangeAvatar";

    @NotNull
    public static final String ACTION_COUNTRY = "country";

    @NotNull
    public static final String ACTION_COUNTRY_CODE_DROP_DOWN = "CountryCodeDropDown";

    @NotNull
    public static final String ACTION_COUNTRY_DROP_DOWN = "CountryDropDown";

    @NotNull
    public static final String ACTION_CREATE_ACCOUNT_MARKETING_OPT = "MarketingOptIn";

    @NotNull
    public static final String ACTION_CREATE_ACCOUNT_SUBMIT = "CreateMyAccount_Submit";

    @NotNull
    public static final String ACTION_CREATE_ACCOUNT_TERMS_CONDITIONS = "TermsAndConditions";

    @NotNull
    public static final String ACTION_CREATE_ACCOUNT_TERMS_OF_USE = "TermsOfUse";

    @NotNull
    public static final String ACTION_DELETE_CREDIT_CARD = "DeleteCreditCard";

    @NotNull
    public static final String ACTION_DISMISS = "Dismiss";

    @NotNull
    public static final String ACTION_EDIT_ACCOUNT_SETTINGS = "EditAccountSettings";

    @NotNull
    public static final String ACTION_EDIT_COMMUNICATION_PREF = "EditCommunicationPref";

    @NotNull
    public static final String ACTION_EDIT_CREDIT_CARD = "EditCreditCard";

    @NotNull
    public static final String ACTION_EDIT_MEMBERSHIPS_AND_PASSES = "MembershipsAndPasses";

    @NotNull
    public static final String ACTION_EDIT_PAYMENT = "EditPayment_Save";

    @NotNull
    public static final String ACTION_EDIT_PAYMENT_METHOD = "PaymentMethod";

    @NotNull
    public static final String ACTION_LINK_AP = "LinkAP";

    @NotNull
    public static final String ACTION_LINK_AP_CANCEL = "LinkAP_Cancel";

    @NotNull
    public static final String ACTION_LINK_AP_OPEN = "LinkAP_Open";

    @NotNull
    public static final String ACTION_LINK_MEP = "LinkMEP";

    @NotNull
    public static final String ACTION_LINK_MEP_CANCEL = "LinkMEP_Cancel";

    @NotNull
    public static final String ACTION_LINK_MEP_OPEN = "LinkMEP_Open";

    @NotNull
    public static final String ACTION_MAGICBANDS_AND_CARDS = "MagicBandsandCards";

    @NotNull
    public static final String ACTION_PRIVACY_POLICY = "PrivatePolicy";

    @NotNull
    public static final String ACTION_REPLACE_PAYMENT = "replacePayment";

    @NotNull
    public static final String ACTION_SCROLL_CHARACTER = "ScrollAvatar";

    @NotNull
    public static final String ACTION_SELECT_CHARACTER = "SelectCharacter";

    @NotNull
    public static final String ACTION_SIGN_IN_COMPLETE = "SignInComplete";

    @NotNull
    public static final String ACTION_SIGN_IN_COMPLETE_FAIL = "SignInCompleteFail";

    @NotNull
    public static final String ACTION_SIGN_IN_UNSUCCESSFUL = "SignInUnsuccessful";

    @NotNull
    public static final String ACTION_SIGN_OUT = "SignOut";

    @NotNull
    public static final String ACTION_STATE_DROP_DOWN = "StateDropDown";

    @NotNull
    public static final String ACTION_USER_ALERT = "User Alert";

    @NotNull
    public static final String ACTION_USER_CALL = "Call";

    @NotNull
    public static final String ADD_PAYMENT_TYPE = "addPayment.type";

    @NotNull
    public static final String AFFILIATIONS = "affiliations";

    @NotNull
    public static final String ALERTS = "alerts";

    @NotNull
    public static final String ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String ALERT_TITLE = "alert.title";

    @NotNull
    public static final String APP_DLR = "DLR";

    @NotNull
    public static final String APP_ID_DLR = "com.disney.dlr";

    @NotNull
    public static final String APP_ID_SDP = "com.disney.shopdisneyparks_goo";

    @NotNull
    public static final String APP_ID_WDW = "com.disney.wdw";

    @NotNull
    public static final String APP_SDP = "SDP";

    @NotNull
    public static final String APP_WDW = "WDW";

    @NotNull
    public static final String ASSETID = "assetid";

    @NotNull
    public static final String CAMPAIGN = "Campaign";

    @NotNull
    public static final String CAMPAIGN_APP_LAUNCH = "Campaign App Launch";

    @NotNull
    public static final String COMMUNICATION_PREF_LINK_CATEGORY = "CommPreferences";

    @NotNull
    public static final String CONFIRMATION_ACCOUNT = "tools/registration/confirmation";

    @NotNull
    public static final String CONTACT_OPIN = "contact.optin";

    @NotNull
    public static final String CONTENT_DASHBOARD = "content/dashboard";

    @NotNull
    public static final String CONTEXT_VALUE_ONE = "1";

    @NotNull
    public static final String CONTEXT_VALUE_TWO = "2";

    @NotNull
    public static final String CONTEXT_VALUE_ZERO = "0";

    @NotNull
    public static final String CREATE_ACCOUNT = "tools/registration/createaccount";

    @NotNull
    public static final String CREATE_ACCOUNT_TERMS_CONDITIONS = "terms-conditions";

    @NotNull
    public static final String DEEP_LINKING_CAMPAIGN = "CMP";

    @NotNull
    public static final String DEEP_LINKING_CAMPAIGN_PREFIX = "ILC-DLR_";

    @NotNull
    public static final String DETAIL_REFURB = "refurb";

    @NotNull
    public static final String DETAIL_WAITTIME = "waittime";

    @NotNull
    public static final String EMAIL_SENT = "emailsent";

    @NotNull
    public static final String ENTITY_TYPE = "entity.type";

    @NotNull
    public static final String FINDER_VIEW_TYPE = "view.type";

    @NotNull
    public static final String GUEST_SWID = "guest.swid";

    @NotNull
    public static final String LINK_AFFILIATIONS = "link.affiliations";

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String LINK_PASS_TYPE = "link.passtype";

    @NotNull
    public static final String LOCATION = "location";

    @NotNull
    public static final String LOGIN_APP = "login.app";

    @NotNull
    public static final String LOGIN_COUNT = "login.count";

    @NotNull
    public static final String LOGIN_FAIL_COUNT = "loginfail.count";

    @NotNull
    public static final String LOGIN_TYPE = "login.type";

    @NotNull
    public static final String LOGIN_TYPE_FINGERPRINT = "Fingerprint";

    @NotNull
    public static final String LOGIN_TYPE_MANUAL = "Manual";

    @NotNull
    public static final String MAP_ZOOM_LEVEL = "zoom.level";

    @NotNull
    public static final String MEMBERSHIPS_AND_PASSES_NONE_DATA = "None";

    @NotNull
    public static final String ONE_SOURCE_ID = "oneSourceId";

    @NotNull
    public static final String PAGE_DETAIL_LAT = "lat";

    @NotNull
    public static final String PAGE_DETAIL_LONG = "long";

    @NotNull
    public static final String PAGE_DETAIL_NAME = "page.detailName";

    @NotNull
    public static final String PAYMENT_METHOD = "paymentMethod";

    @NotNull
    public static final String PAYMENT_METHOD_INFORMATION = "tools/account/profile/paymentmethod";

    @NotNull
    public static final String PAYMENT_TYPE_MANUAL = "Manual";

    @NotNull
    public static final String PAYMENT_TYPE_SCAN = "Scan";

    @NotNull
    public static final String PRIMARY_AFFILIATIONS = "primary.affiliations";

    @NotNull
    public static final String PRIMARY_PASS_TYPE = "primary.passtype";

    @NotNull
    public static final String PRIVACY_POLICY_DOMAIN = "disneyprivacycenter";

    @NotNull
    public static final String PROFILE_ALERT_TITLE = "Profile";

    @NotNull
    public static final String PROFILE_LINK_CATEGORY = "Profile";

    @NotNull
    public static final String PW_SHOWN = "password.shown";

    @NotNull
    public static final String REMINDERS = "reminders";

    @NotNull
    public static final String SERVICE_ERROR = "service.error";

    @NotNull
    public static final String STATE_ADD_PAYMENT_METHOD = "tools/account/profile/addpaymentmethod";

    @NotNull
    public static final String STATE_ADD_PAYMENT_METHOD_CONFIRMATION = "tools/account/profile/addpaymentmethod/confirmation";

    @NotNull
    public static final String STATE_AVATAR_CHANGE_CHARACTER = "tools/account/profile/changecharacter";

    @NotNull
    public static final String STATE_CONTENT_FINDER = "content/finder";

    @NotNull
    public static final String STATE_CREATE_ACCOUNT = "tools/login/createaccount";

    @NotNull
    public static final String STATE_EDIT_PAYMENT_METHOD = "tools/account/profile/editpaymentmethod";

    @NotNull
    public static final String STATE_EDIT_PAYMENT_METHOD_CONFIRMATION = "tools/account/profile/editpaymentmethod/confirmation";

    @NotNull
    public static final String STATE_MEMBERSHIPS_AND_PASSES = "content/profile/membershipandpasses";

    @NotNull
    public static final String STATE_PROFILE = "tools/account/profile";

    @NotNull
    public static final String STATE_PW_LOCKOUT = "tools/signin/passwordlockout";

    @NotNull
    public static final String STATE_RESET_PW_DUE_SECURITY_EVENT = "tools/account/profile/resetpassword";

    @NotNull
    public static final String STATE_WELCOMEBACK = "tools/login/welcomeback";

    @NotNull
    public static final String TOUCH_ID_ENABLED = "touchid.enabled";

    @NotNull
    public static final String VIEW_TYPE = "view.type";

    @NotNull
    public static final AnalyticsConstants INSTANCE = new AnalyticsConstants();

    @NotNull
    public static final String ACCOUNT_LINK_CATEGORY = "Account";

    @JvmField
    public static final Map.Entry<String, String> ACCOUNT_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", ACCOUNT_LINK_CATEGORY);

    @JvmField
    public static final Map.Entry<String, String> PROFILE_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", "Profile");

    @NotNull
    public static final String REG_LINK_CATEGORY = "Reg";

    @JvmField
    public static final Map.Entry<String, String> REG_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", REG_LINK_CATEGORY);

    @NotNull
    public static final String FINDER_LINK_CATEGORY = "Finder";

    @JvmField
    public static final Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", FINDER_LINK_CATEGORY);

    @NotNull
    public static final String DASHBOARD_LINK_CATEGORY = "Dashboard";

    @JvmField
    public static final Map.Entry<String, String> DASHBOARD_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", DASHBOARD_LINK_CATEGORY);

    @NotNull
    public static final String SIGN_IN_LINK_CATEGORY = "SignIn";

    @JvmField
    public static final Map.Entry<String, String> SIGN_IN_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", SIGN_IN_LINK_CATEGORY);

    @NotNull
    public static final String WELCOME_LINK_CATEGORY = "Welcome";

    @JvmField
    public static final Map.Entry<String, String> WELCOME_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", WELCOME_LINK_CATEGORY);

    @NotNull
    public static final String ABOUT_LINK_CATEGORY = "About";

    @JvmField
    public static final Map.Entry<String, String> ABOUT_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", ABOUT_LINK_CATEGORY);

    @NotNull
    public static final String PW_LOCKOUT_LINK_CATEGORY = "PWLockout";

    @JvmField
    public static final Map.Entry<String, String> PW_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", PW_LOCKOUT_LINK_CATEGORY);

    @NotNull
    public static final String PW_SECURITY_LOCKOUT_LINK_CATEGORY = "ResetPassword";

    @JvmField
    public static final Map.Entry<String, String> PW_SECURITY_LOCKOUT_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", PW_SECURITY_LOCKOUT_LINK_CATEGORY);

    @JvmField
    public static final Map.Entry<String, String> USER_ALERT_TITLE_MESSAGE_ENTRY = q1.m("alert.title", "Profile");

    private AnalyticsConstants() {
    }

    @JvmStatic
    @NotNull
    public static final Map.Entry<String, String> createLinkCategoryMap(@NotNull String linkCategory) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        return PairExtensionsKt.toMapEntry(new Pair("link.category", linkCategory));
    }

    @JvmStatic
    @NotNull
    public static final String getBooleanAsString(boolean value) {
        return value ? CONTEXT_VALUE_ONE : "0";
    }

    @JvmStatic
    @NotNull
    public static final Map.Entry<String, String> getEntryFromDeepLinking(@NotNull Uri deepLinkData, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String queryParameter = deepLinkData.getQueryParameter(DEEP_LINKING_CAMPAIGN);
        if (queryParameter == null) {
            queryParameter = DEEP_LINKING_CAMPAIGN_PREFIX + defaultValue;
        }
        return PairExtensionsKt.toMapEntry(new Pair(CAMPAIGN, queryParameter));
    }

    @JvmStatic
    @NotNull
    public static final String getFinderViewTypeAsString(boolean isListView) {
        return isListView ? "List" : "Map";
    }

    @JvmStatic
    @NotNull
    public static final String getPaymentTypeAsString(boolean value) {
        return value ? PAYMENT_TYPE_SCAN : "Manual";
    }
}
