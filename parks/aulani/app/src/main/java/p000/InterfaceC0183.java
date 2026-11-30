package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδδαα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public interface InterfaceC0183 {

    /* JADX INFO: renamed from: с044104410441ссс, reason: contains not printable characters */
    public static final int f655044104410441 = -1;

    /* JADX INFO: renamed from: с0441с0441ссс, reason: contains not printable characters */
    public static final int f65604410441 = 0;

    /* JADX INFO: renamed from: сс04410441ссс, reason: contains not printable characters */
    public static final int f65704410441 = 1;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδδαα$αδαδδαα, reason: contains not printable characters */
    public enum EnumC0184 {
        f6610441,
        f65904410441,
        f66004410441
    }

    boolean autoConnect();

    int getApduFragmentTimeout();

    int getApduTimeout();

    int getConnectionPriority();

    int getConnectionTimeout();

    int getDisconnectionTimeout();

    byte[] getEotPayload();

    int physicalFlags();

    boolean shouldNegotiateMtu();

    int transportFlags();
}
