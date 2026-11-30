package kotlin;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.jvm.internal.Intrinsics;
import qo0.a;
import yo0.d;

/* JADX INFO: renamed from: kh0.m, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$¨\u0006%"}, d2 = {"Lkh0/m;", MMEConstants.EMPTY, MMEConstants.EMPTY, "content", MMEConstants.EMPTY, "lookupLinks", "Lqo0/a;", "flavour", "Lyo0/d;", "parser", "Lkh0/l0;", "referenceLinkHandler", "<init>", "(Ljava/lang/String;ZLqo0/a;Lyo0/d;Lkh0/l0;)V", "toString", "()Ljava/lang/String;", MMEConstants.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "Lqo0/a;", "getFlavour", "()Lqo0/a;", "d", "Lyo0/d;", "()Lyo0/d;", "e", "Lkh0/l0;", "()Lkh0/l0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class Input {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean lookupLinks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final a flavour;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final d parser;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final l0 referenceLinkHandler;

    public Input(String str, boolean z, a aVar, d dVar, l0 l0Var) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "flavour");
        Intrinsics.checkNotNullParameter(dVar, "parser");
        Intrinsics.checkNotNullParameter(l0Var, "referenceLinkHandler");
        this.content = str;
        this.lookupLinks = z;
        this.flavour = aVar;
        this.parser = dVar;
        this.referenceLinkHandler = l0Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getLookupLinks() {
        return this.lookupLinks;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getParser() {
        return this.parser;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final l0 getReferenceLinkHandler() {
        return this.referenceLinkHandler;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Input)) {
            return false;
        }
        Input input = (Input) other;
        return Intrinsics.areEqual(this.content, input.content) && this.lookupLinks == input.lookupLinks && Intrinsics.areEqual(this.flavour, input.flavour) && Intrinsics.areEqual(this.parser, input.parser) && Intrinsics.areEqual(this.referenceLinkHandler, input.referenceLinkHandler);
    }

    public int hashCode() {
        return (((((((this.content.hashCode() * 31) + Boolean.hashCode(this.lookupLinks)) * 31) + this.flavour.hashCode()) * 31) + this.parser.hashCode()) * 31) + this.referenceLinkHandler.hashCode();
    }

    public String toString() {
        return "Input(content=" + this.content + ", lookupLinks=" + this.lookupLinks + ", flavour=" + this.flavour + ", parser=" + this.parser + ", referenceLinkHandler=" + this.referenceLinkHandler + ")";
    }
}
