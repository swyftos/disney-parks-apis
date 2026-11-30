package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/b;", "", "Lwt/e;", "packager", "Lpt/c;", "agtLogger", "<init>", "(Lwt/e;Lpt/c;)V", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "bluetoothPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "centralInfo", "", "a", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;", "commandValue", "b", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "directiveName", "c", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwt/e;", "Lpt/c;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAGTOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AGTOperation.kt\ncom/disney/wdpro/hawkeye/headless/agt/AGTOperation\n+ 2 ControlEnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ControlEnvelopeKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ResponseKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ResponseKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 HeaderKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/HeaderKtKt\n+ 7 ScopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKtKt\n+ 8 EnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/EnvelopeKtKt\n*L\n1#1,130:1\n8#2:131\n8#2:137\n1#3:132\n1#3:134\n1#3:138\n1#3:142\n1#3:144\n1#3:146\n8#4:133\n1869#5,2:135\n1869#5,2:139\n1869#5,2:147\n8#6:141\n8#7:143\n8#8:145\n*S KotlinDebug\n*F\n+ 1 AGTOperation.kt\ncom/disney/wdpro/hawkeye/headless/agt/AGTOperation\n*L\n34#1:131\n57#1:137\n34#1:132\n36#1:134\n57#1:138\n76#1:142\n87#1:144\n94#1:146\n36#1:133\n47#1:135,2\n66#1:139,2\n121#1:147,2\n76#1:141\n87#1:143\n94#1:145\n*E\n"})
public final class b {

    @NotNull
    private final pt.c agtLogger;

    @NotNull
    private final wt.e packager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {49}, m = "sendCentralInformationCommand", n = {"bluetoothPeripheral", "centralInfo", "payload", "packets", "$this$forEach$iv", "element$iv", "packet", "chara", "$i$f$forEach", "$i$a$-forEach-AGTOperation$sendCentralInformationCommand$2", "$i$a$-let-AGTOperation$sendCentralInformationCommand$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {68}, m = "sendControlCommand", n = {"bluetoothPeripheral", "commandValue", "payload", "packets", "$this$forEach$iv", "element$iv", "it", "chara", "$i$f$forEach", "$i$a$-forEach-AGTOperation$sendControlCommand$2", "$i$a$-let-AGTOperation$sendControlCommand$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2"}, v = 1)
    static final class C0040b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C0040b(Continuation<? super C0040b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.b(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {RecyclerViewConstants.SELECTED_PASSES_SECTION}, m = "sendDirective", n = {"bluetoothPeripheral", "directiveName", "headerBuilder", "payload", "packets", "$this$forEach$iv", "element$iv", "it", "chara", "$i$f$forEach", "$i$a$-forEach-AGTOperation$sendDirective$2", "$i$a$-let-AGTOperation$sendDirective$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2"}, v = 1)
    static final class c extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.c(null, null, this);
        }
    }

    public b(@NotNull wt.e eVar, @NotNull pt.c cVar) {
        Intrinsics.checkNotNullParameter(eVar, "packager");
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.packager = eVar;
        this.agtLogger = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:29:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x013a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x013a -> B:31:0x0140). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.ble.h r13, @org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformation r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.b.a(com.disney.wdpro.hawkeye.headless.ble.h, com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central$CentralInformation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x011e  */
    /* JADX WARN: Code duplicated, block: B:36:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x011e -> B:31:0x0124). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.ble.h r13, @org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.Command r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.b.b(com.disney.wdpro.hawkeye.headless.ble.h, com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories$Command, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0163  */
    /* JADX WARN: Code duplicated, block: B:29:0x0184  */
    /* JADX WARN: Code duplicated, block: B:31:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:34:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x01c8 -> B:33:0x01ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x01d5 -> B:35:0x01d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.ble.h r18, @org.jetbrains.annotations.NotNull com.disney.wdpro.hawkeye.headless.agt.directive.f r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.b.c(com.disney.wdpro.hawkeye.headless.ble.h, com.disney.wdpro.hawkeye.headless.agt.directive.f, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
