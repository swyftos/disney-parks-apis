package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.j;
import com.google.protobuf.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000bJ*\u0010\f\u001a\u00020\r2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt;", StringUtils.EMPTY, "<init>", "()V", "actionMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeactionMappings", "stateMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "-initializestateMappings", "Dsl", "ActionMappingsKt", "StateMappingsKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n1#2:581\n*E\n"})
public final class SemanticsKt {

    @NotNull
    public static final SemanticsKt INSTANCE = new SemanticsKt();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt;", StringUtils.EMPTY, "<init>", "()V", "directive", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializedirective", "Dsl", "DirectiveKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSemanticsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n1#2:581\n*E\n"})
    public static final class ActionMappingsKt {

        @NotNull
        public static final ActionMappingsKt INSTANCE = new ActionMappingsKt();

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DirectiveKt {

            @NotNull
            public static final DirectiveKt INSTANCE = new DirectiveKt();

            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", StringUtils.EMPTY, "clearName", "()V", "clearPayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;", StringUtils.EMPTY, "value", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "Lcom/google/protobuf/j;", "getPayload", "()Lcom/google/protobuf/j;", "setPayload", "(Lcom/google/protobuf/j;)V", "payload", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                @NotNull
                public static final Companion INSTANCE = new Companion(null);

                @NotNull
                private final SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder _builder;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }

                    private Companion() {
                    }
                }

                public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                @PublishedApi
                public final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings.Directive _build() throws v2 {
                    SemanticsOuterClass.Semantics.ActionMappings.Directive directiveM9220build = this._builder.m9220build();
                    Intrinsics.checkNotNullExpressionValue(directiveM9220build, "build(...)");
                    return directiveM9220build;
                }

                public final void clearName() {
                    this._builder.clearName();
                }

                public final void clearPayload() {
                    this._builder.clearPayload();
                }

                @JvmName(name = "getName")
                @NotNull
                public final String getName() {
                    String name = this._builder.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return name;
                }

                @JvmName(name = "getPayload")
                @NotNull
                public final j getPayload() {
                    j payload = this._builder.getPayload();
                    Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                    return payload;
                }

                @JvmName(name = "setName")
                public final void setName(@NotNull String str) {
                    Intrinsics.checkNotNullParameter(str, "value");
                    this._builder.setName(str);
                }

                @JvmName(name = "setPayload")
                public final void setPayload(@NotNull j jVar) {
                    Intrinsics.checkNotNullParameter(jVar, "value");
                    this._builder.setPayload(jVar);
                }

                private Dsl(SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builder) {
                    this._builder = builder;
                }
            }

            private DirectiveKt() {
            }
        }

        @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 52\u00020\u0001:\u000256B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b(\u0010)R$\u00100\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u00104\u001a\u0002018G¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$ActionsEnum;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$ActionsProxy;", "value", StringUtils.EMPTY, "addActions", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$ActionsEnum;)V", "add", "plusAssignActions", "plusAssign", StringUtils.EMPTY, "values", "addAllActions", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllActions", StringUtils.EMPTY, "index", "setActions", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$ActionsEnum;)V", "set", "clearActions", "(Lyc0/a;)V", "clear", "clearDirective", "()V", StringUtils.EMPTY, "hasDirective", "()Z", "clearType", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;", "getActions", "()Lyc0/a;", "actions", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "getDirective", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "setDirective", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;)V", "directive", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$TypeCase;", "typeCase", "Companion", "ActionsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final SemanticsOuterClass.Semantics.ActionMappings.Builder _builder;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$ActionsProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ActionsProxy extends yc0.c {
                private ActionsProxy() {
                }
            }

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.ActionMappings.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.ActionMappings.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings _build() throws v2 {
                SemanticsOuterClass.Semantics.ActionMappings actionMappingsM9178build = this._builder.m9178build();
                Intrinsics.checkNotNullExpressionValue(actionMappingsM9178build, "build(...)");
                return actionMappingsM9178build;
            }

            @JvmName(name = "addActions")
            public final /* synthetic */ void addActions(yc0.a aVar, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum actionsEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(actionsEnum, "value");
                this._builder.addActions(actionsEnum);
            }

            @JvmName(name = "addAllActions")
            public final /* synthetic */ void addAllActions(yc0.a aVar, Iterable iterable) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(iterable, "values");
                this._builder.addAllActions(iterable);
            }

            @JvmName(name = "clearActions")
            public final /* synthetic */ void clearActions(yc0.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                this._builder.clearActions();
            }

            public final void clearDirective() {
                this._builder.clearDirective();
            }

            public final void clearType() {
                this._builder.clearType();
            }

            public final /* synthetic */ yc0.a getActions() {
                List<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum> actionsList = this._builder.getActionsList();
                Intrinsics.checkNotNullExpressionValue(actionsList, "getActionsList(...)");
                return new yc0.a(actionsList);
            }

            @JvmName(name = "getDirective")
            @NotNull
            public final SemanticsOuterClass.Semantics.ActionMappings.Directive getDirective() {
                SemanticsOuterClass.Semantics.ActionMappings.Directive directive = this._builder.getDirective();
                Intrinsics.checkNotNullExpressionValue(directive, "getDirective(...)");
                return directive;
            }

            @JvmName(name = "getTypeCase")
            @NotNull
            public final SemanticsOuterClass.Semantics.ActionMappings.TypeCase getTypeCase() {
                SemanticsOuterClass.Semantics.ActionMappings.TypeCase typeCase = this._builder.getTypeCase();
                Intrinsics.checkNotNullExpressionValue(typeCase, "getTypeCase(...)");
                return typeCase;
            }

            public final boolean hasDirective() {
                return this._builder.hasDirective();
            }

            @JvmName(name = "plusAssignActions")
            public final /* synthetic */ void plusAssignActions(yc0.a<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum, ActionsProxy> aVar, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum actionsEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(actionsEnum, "value");
                addActions(aVar, actionsEnum);
            }

            @JvmName(name = "plusAssignAllActions")
            public final /* synthetic */ void plusAssignAllActions(yc0.a<SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum, ActionsProxy> aVar, Iterable<? extends SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum> iterable) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(iterable, "values");
                addAllActions(aVar, iterable);
            }

            @JvmName(name = "setActions")
            public final /* synthetic */ void setActions(yc0.a aVar, int i, SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum actionsEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(actionsEnum, "value");
                this._builder.setActions(i, actionsEnum);
            }

            @JvmName(name = "setDirective")
            public final void setDirective(@NotNull SemanticsOuterClass.Semantics.ActionMappings.Directive directive) {
                Intrinsics.checkNotNullParameter(directive, "value");
                this._builder.setDirective(directive);
            }

            private Dsl(SemanticsOuterClass.Semantics.ActionMappings.Builder builder) {
                this._builder = builder;
            }
        }

        private ActionMappingsKt() {
        }

        @JvmName(name = "-initializedirective")
        @NotNull
        /* JADX INFO: renamed from: -initializedirective, reason: not valid java name */
        public final SemanticsOuterClass.Semantics.ActionMappings.Directive m9160initializedirective(@NotNull Function1<? super DirectiveKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            DirectiveKt.Dsl.Companion companion = DirectiveKt.Dsl.INSTANCE;
            SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builderNewBuilder = SemanticsOuterClass.Semantics.ActionMappings.Directive.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            DirectiveKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 12\u00020\u0001:\u0003123B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0087\n¢\u0006\u0004\b%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0007¢\u0006\u0004\b&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0087\n¢\u0006\u0004\b'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007¢\u0006\u0004\b*\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F¢\u0006\u0006\u001a\u0004\b/\u0010-¨\u00064"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$ActionMappingsProxy;", "value", StringUtils.EMPTY, "addActionMappings", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;)V", "add", "plusAssignActionMappings", "plusAssign", StringUtils.EMPTY, "values", "addAllActionMappings", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllActionMappings", StringUtils.EMPTY, "index", "setActionMappings", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;)V", "set", "clearActionMappings", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$StateMappingsProxy;", "addStateMappings", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;)V", "plusAssignStateMappings", "addAllStateMappings", "plusAssignAllStateMappings", "setStateMappings", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;)V", "clearStateMappings", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;", "getActionMappings", "()Lyc0/a;", "actionMappings", "getStateMappings", "stateMappings", "Companion", "ActionMappingsProxy", "StateMappingsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SemanticsOuterClass.Semantics.Builder _builder;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$ActionMappingsProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ActionMappingsProxy extends yc0.c {
            private ActionMappingsProxy() {
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl$StateMappingsProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StateMappingsProxy extends yc0.c {
            private StateMappingsProxy() {
            }
        }

        public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ SemanticsOuterClass.Semantics _build() throws v2 {
            SemanticsOuterClass.Semantics semanticsM9256build = this._builder.m9256build();
            Intrinsics.checkNotNullExpressionValue(semanticsM9256build, "build(...)");
            return semanticsM9256build;
        }

        @JvmName(name = "addActionMappings")
        public final /* synthetic */ void addActionMappings(yc0.a aVar, SemanticsOuterClass.Semantics.ActionMappings actionMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(actionMappings, "value");
            this._builder.addActionMappings(actionMappings);
        }

        @JvmName(name = "addAllActionMappings")
        public final /* synthetic */ void addAllActionMappings(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllActionMappings(iterable);
        }

        @JvmName(name = "addAllStateMappings")
        public final /* synthetic */ void addAllStateMappings(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllStateMappings(iterable);
        }

        @JvmName(name = "addStateMappings")
        public final /* synthetic */ void addStateMappings(yc0.a aVar, SemanticsOuterClass.Semantics.StateMappings stateMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(stateMappings, "value");
            this._builder.addStateMappings(stateMappings);
        }

        @JvmName(name = "clearActionMappings")
        public final /* synthetic */ void clearActionMappings(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearActionMappings();
        }

        @JvmName(name = "clearStateMappings")
        public final /* synthetic */ void clearStateMappings(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearStateMappings();
        }

        public final /* synthetic */ yc0.a getActionMappings() {
            List<SemanticsOuterClass.Semantics.ActionMappings> actionMappingsList = this._builder.getActionMappingsList();
            Intrinsics.checkNotNullExpressionValue(actionMappingsList, "getActionMappingsList(...)");
            return new yc0.a(actionMappingsList);
        }

        public final /* synthetic */ yc0.a getStateMappings() {
            List<SemanticsOuterClass.Semantics.StateMappings> stateMappingsList = this._builder.getStateMappingsList();
            Intrinsics.checkNotNullExpressionValue(stateMappingsList, "getStateMappingsList(...)");
            return new yc0.a(stateMappingsList);
        }

        @JvmName(name = "plusAssignActionMappings")
        public final /* synthetic */ void plusAssignActionMappings(yc0.a<SemanticsOuterClass.Semantics.ActionMappings, ActionMappingsProxy> aVar, SemanticsOuterClass.Semantics.ActionMappings actionMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(actionMappings, "value");
            addActionMappings(aVar, actionMappings);
        }

        @JvmName(name = "plusAssignAllActionMappings")
        public final /* synthetic */ void plusAssignAllActionMappings(yc0.a<SemanticsOuterClass.Semantics.ActionMappings, ActionMappingsProxy> aVar, Iterable<SemanticsOuterClass.Semantics.ActionMappings> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllActionMappings(aVar, iterable);
        }

        @JvmName(name = "plusAssignAllStateMappings")
        public final /* synthetic */ void plusAssignAllStateMappings(yc0.a<SemanticsOuterClass.Semantics.StateMappings, StateMappingsProxy> aVar, Iterable<SemanticsOuterClass.Semantics.StateMappings> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllStateMappings(aVar, iterable);
        }

        @JvmName(name = "plusAssignStateMappings")
        public final /* synthetic */ void plusAssignStateMappings(yc0.a<SemanticsOuterClass.Semantics.StateMappings, StateMappingsProxy> aVar, SemanticsOuterClass.Semantics.StateMappings stateMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(stateMappings, "value");
            addStateMappings(aVar, stateMappings);
        }

        @JvmName(name = "setActionMappings")
        public final /* synthetic */ void setActionMappings(yc0.a aVar, int i, SemanticsOuterClass.Semantics.ActionMappings actionMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(actionMappings, "value");
            this._builder.setActionMappings(i, actionMappings);
        }

        @JvmName(name = "setStateMappings")
        public final /* synthetic */ void setStateMappings(yc0.a aVar, int i, SemanticsOuterClass.Semantics.StateMappings stateMappings) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(stateMappings, "value");
            this._builder.setStateMappings(i, stateMappings);
        }

        private Dsl(SemanticsOuterClass.Semantics.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt;", StringUtils.EMPTY, "<init>", "()V", "range", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializerange", "Dsl", "RangeKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSemanticsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n1#2:581\n*E\n"})
    public static final class StateMappingsKt {

        @NotNull
        public static final StateMappingsKt INSTANCE = new StateMappingsKt();

        @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\"J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u0010\f\u001a\u00020-2\u0006\u0010\f\u001a\u00020-8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00107\u001a\u0002022\u0006\u0010\f\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0011\u0010;\u001a\u0002088G¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$StatesEnum;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$StatesProxy;", "value", StringUtils.EMPTY, "addStates", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$StatesEnum;)V", "add", "plusAssignStates", "plusAssign", StringUtils.EMPTY, "values", "addAllStates", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllStates", StringUtils.EMPTY, "index", "setStates", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$StatesEnum;)V", "set", "clearStates", "(Lyc0/a;)V", "clear", "clearValue", "()V", StringUtils.EMPTY, "hasValue", "()Z", "clearRange", "hasRange", "clearType", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;", "getStates", "()Lyc0/a;", "states", "Lcom/google/protobuf/j;", "getValue", "()Lcom/google/protobuf/j;", "setValue", "(Lcom/google/protobuf/j;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "getRange", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "setRange", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;)V", "range", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$TypeCase;", "typeCase", "Companion", "StatesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final SemanticsOuterClass.Semantics.StateMappings.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.StateMappings.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl$StatesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class StatesProxy extends yc0.c {
                private StatesProxy() {
                }
            }

            public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.StateMappings.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings _build() throws v2 {
                SemanticsOuterClass.Semantics.StateMappings stateMappingsM9298build = this._builder.m9298build();
                Intrinsics.checkNotNullExpressionValue(stateMappingsM9298build, "build(...)");
                return stateMappingsM9298build;
            }

            @JvmName(name = "addAllStates")
            public final /* synthetic */ void addAllStates(yc0.a aVar, Iterable iterable) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(iterable, "values");
                this._builder.addAllStates(iterable);
            }

            @JvmName(name = "addStates")
            public final /* synthetic */ void addStates(yc0.a aVar, SemanticsOuterClass.Semantics.StateMappings.StatesEnum statesEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(statesEnum, "value");
                this._builder.addStates(statesEnum);
            }

            public final void clearRange() {
                this._builder.clearRange();
            }

            @JvmName(name = "clearStates")
            public final /* synthetic */ void clearStates(yc0.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                this._builder.clearStates();
            }

            public final void clearType() {
                this._builder.clearType();
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getRange")
            @NotNull
            public final SemanticsOuterClass.Semantics.StateMappings.Range getRange() {
                SemanticsOuterClass.Semantics.StateMappings.Range range = this._builder.getRange();
                Intrinsics.checkNotNullExpressionValue(range, "getRange(...)");
                return range;
            }

            public final /* synthetic */ yc0.a getStates() {
                List<SemanticsOuterClass.Semantics.StateMappings.StatesEnum> statesList = this._builder.getStatesList();
                Intrinsics.checkNotNullExpressionValue(statesList, "getStatesList(...)");
                return new yc0.a(statesList);
            }

            @JvmName(name = "getTypeCase")
            @NotNull
            public final SemanticsOuterClass.Semantics.StateMappings.TypeCase getTypeCase() {
                SemanticsOuterClass.Semantics.StateMappings.TypeCase typeCase = this._builder.getTypeCase();
                Intrinsics.checkNotNullExpressionValue(typeCase, "getTypeCase(...)");
                return typeCase;
            }

            @JvmName(name = "getValue")
            @NotNull
            public final j getValue() {
                j value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            public final boolean hasRange() {
                return this._builder.hasRange();
            }

            public final boolean hasValue() {
                return this._builder.hasValue();
            }

            @JvmName(name = "plusAssignAllStates")
            public final /* synthetic */ void plusAssignAllStates(yc0.a<SemanticsOuterClass.Semantics.StateMappings.StatesEnum, StatesProxy> aVar, Iterable<? extends SemanticsOuterClass.Semantics.StateMappings.StatesEnum> iterable) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(iterable, "values");
                addAllStates(aVar, iterable);
            }

            @JvmName(name = "plusAssignStates")
            public final /* synthetic */ void plusAssignStates(yc0.a<SemanticsOuterClass.Semantics.StateMappings.StatesEnum, StatesProxy> aVar, SemanticsOuterClass.Semantics.StateMappings.StatesEnum statesEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(statesEnum, "value");
                addStates(aVar, statesEnum);
            }

            @JvmName(name = "setRange")
            public final void setRange(@NotNull SemanticsOuterClass.Semantics.StateMappings.Range range) {
                Intrinsics.checkNotNullParameter(range, "value");
                this._builder.setRange(range);
            }

            @JvmName(name = "setStates")
            public final /* synthetic */ void setStates(yc0.a aVar, int i, SemanticsOuterClass.Semantics.StateMappings.StatesEnum statesEnum) {
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(statesEnum, "value");
                this._builder.setStates(i, statesEnum);
            }

            @JvmName(name = "setValue")
            public final void setValue(@NotNull j jVar) {
                Intrinsics.checkNotNullParameter(jVar, "value");
                this._builder.setValue(jVar);
            }

            private Dsl(SemanticsOuterClass.Semantics.StateMappings.Builder builder) {
                this._builder = builder;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RangeKt {

            @NotNull
            public static final RangeKt INSTANCE = new RangeKt();

            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "minimumValue", "getMinimumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setMinimumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "clearMinimumValue", StringUtils.EMPTY, "hasMinimumValue", StringUtils.EMPTY, "maximumValue", "getMaximumValue", "setMaximumValue", "clearMaximumValue", "hasMaximumValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                @NotNull
                public static final Companion INSTANCE = new Companion(null);

                @NotNull
                private final SemanticsOuterClass.Semantics.StateMappings.Range.Builder _builder;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }

                    private Companion() {
                    }
                }

                public /* synthetic */ Dsl(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                @PublishedApi
                public final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings.Range _build() throws v2 {
                    SemanticsOuterClass.Semantics.StateMappings.Range rangeM9340build = this._builder.m9340build();
                    Intrinsics.checkNotNullExpressionValue(rangeM9340build, "build(...)");
                    return rangeM9340build;
                }

                public final void clearMaximumValue() {
                    this._builder.clearMaximumValue();
                }

                public final void clearMinimumValue() {
                    this._builder.clearMinimumValue();
                }

                @JvmName(name = "getMaximumValue")
                @NotNull
                public final NumberOuterClass.Number getMaximumValue() {
                    NumberOuterClass.Number maximumValue = this._builder.getMaximumValue();
                    Intrinsics.checkNotNullExpressionValue(maximumValue, "getMaximumValue(...)");
                    return maximumValue;
                }

                @JvmName(name = "getMinimumValue")
                @NotNull
                public final NumberOuterClass.Number getMinimumValue() {
                    NumberOuterClass.Number minimumValue = this._builder.getMinimumValue();
                    Intrinsics.checkNotNullExpressionValue(minimumValue, "getMinimumValue(...)");
                    return minimumValue;
                }

                public final boolean hasMaximumValue() {
                    return this._builder.hasMaximumValue();
                }

                public final boolean hasMinimumValue() {
                    return this._builder.hasMinimumValue();
                }

                @JvmName(name = "setMaximumValue")
                public final void setMaximumValue(@NotNull NumberOuterClass.Number number) {
                    Intrinsics.checkNotNullParameter(number, "value");
                    this._builder.setMaximumValue(number);
                }

                @JvmName(name = "setMinimumValue")
                public final void setMinimumValue(@NotNull NumberOuterClass.Number number) {
                    Intrinsics.checkNotNullParameter(number, "value");
                    this._builder.setMinimumValue(number);
                }

                private Dsl(SemanticsOuterClass.Semantics.StateMappings.Range.Builder builder) {
                    this._builder = builder;
                }
            }

            private RangeKt() {
            }
        }

        private StateMappingsKt() {
        }

        @JvmName(name = "-initializerange")
        @NotNull
        /* JADX INFO: renamed from: -initializerange, reason: not valid java name */
        public final SemanticsOuterClass.Semantics.StateMappings.Range m9161initializerange(@NotNull Function1<? super RangeKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            RangeKt.Dsl.Companion companion = RangeKt.Dsl.INSTANCE;
            SemanticsOuterClass.Semantics.StateMappings.Range.Builder builderNewBuilder = SemanticsOuterClass.Semantics.StateMappings.Range.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            RangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    private SemanticsKt() {
    }

    @JvmName(name = "-initializeactionMappings")
    @NotNull
    /* JADX INFO: renamed from: -initializeactionMappings, reason: not valid java name */
    public final SemanticsOuterClass.Semantics.ActionMappings m9158initializeactionMappings(@NotNull Function1<? super ActionMappingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ActionMappingsKt.Dsl.Companion companion = ActionMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.ActionMappings.Builder builderNewBuilder = SemanticsOuterClass.Semantics.ActionMappings.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ActionMappingsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    @JvmName(name = "-initializestateMappings")
    @NotNull
    /* JADX INFO: renamed from: -initializestateMappings, reason: not valid java name */
    public final SemanticsOuterClass.Semantics.StateMappings m9159initializestateMappings(@NotNull Function1<? super StateMappingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateMappingsKt.Dsl.Companion companion = StateMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.StateMappings.Builder builderNewBuilder = SemanticsOuterClass.Semantics.StateMappings.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        StateMappingsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
