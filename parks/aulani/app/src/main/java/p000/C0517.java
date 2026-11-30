package p000;

import android.net.Uri;
import com.assaabloy.mobilekeys.api.SeosResource;
import com.assaabloy.mobilekeys.api.SeosResourceException;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόόόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0517 implements SeosResource {

    /* JADX INFO: renamed from: щ04490449щ0449щщ, reason: contains not printable characters */
    private final byte[] f2420044904490449;

    /* JADX INFO: renamed from: щ0449щ04490449щщ, reason: contains not printable characters */
    private final Uri f2421044904490449;

    /* JADX INFO: renamed from: щщ0449щ0449щщ, reason: contains not printable characters */
    private final Socket f242204490449;

    /* JADX INFO: renamed from: щщщ04490449щщ, reason: contains not printable characters */
    private final NetworkParameters f242304490449;

    public C0517(NetworkParameters networkParameters, Uri uri, int i) throws SocketException {
        Intrinsics.checkParameterIsNotNull(networkParameters, C0441.m1559040F040F040F("\ny\nw\u0003y\bw\u0004\u0004", (char) (C0419.m1520046D046D046D() ^ 402053498), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Intrinsics.checkParameterIsNotNull(uri, C0441.m1557040F040F040F040F("gl>", (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0421.m1523046D046D046D046D() ^ (-2116079815)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        this.f242304490449 = networkParameters;
        this.f2421044904490449 = uri;
        Socket socket = new Socket();
        socket.setSoTimeout(networkParameters.packetTimeout());
        this.f242204490449 = socket;
        this.f2420044904490449 = new byte[i];
    }

    public /* synthetic */ C0517(NetworkParameters networkParameters, Uri uri, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(networkParameters, uri, (i2 & 4) != 0 ? 1048576 : i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.SeosResourceException */
    public void close() throws Throwable {
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("um\u0004o=~v\u0007Ag\u0005y\u0003}\u000e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))).getMethod(C0441.m1559040F040F040F("\u0017\u001f!$\u0015", (char) (C0420.m1522046D046D() ^ 831683053), (char) (C0418.m1516046D046D046D() ^ 1672317488)), new Class[0]).invoke(this.f242204490449, new Object[0]);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (IOException e2) {
            throw new SeosResourceException(C0441.m1559040F040F040F("\u001bFKA8r@@Dn19;>/h;6)0)7", (char) (C0419.m1520046D046D046D() ^ 402053561), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), e2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.SeosResourceException */
    public void open() throws Exception {
        try {
            Socket socket = this.f242204490449;
            StringBuilder sb = new StringBuilder();
            String host = this.f2421044904490449.getHost();
            if (host == null) {
                Intrinsics.throwNpe();
            }
            socket.connect(new InetSocketAddress(sb.append(host).append(this.f2421044904490449.getPath()).toString(), this.f2421044904490449.getPort()), this.f242304490449.connectionTimeout());
            Unit unit = Unit.INSTANCE;
        } catch (Exception e) {
            if (!(e instanceof IOException) && !(e instanceof SocketTimeoutException)) {
                throw e;
            }
            throw new SeosResourceException(C0441.m1557040F040F040F040F("Epukb\u001djjn\u0019gg[c\u0014faT[Tb", (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0421.m1523046D046D046D046D() ^ (-2116079736)), (char) (C0420.m1522046D046D() ^ 831682817)), e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.SeosResourceException */
    public ApduCommand read() throws Exception {
        try {
            try {
                int i = ((InputStream) Class.forName(C0441.m1557040F040F040F040F("( 6\"o1)9s\u001a7,50@", (char) (C0419.m1520046D046D046D() ^ 402053561), (char) (C0421.m1523046D046D046D046D() ^ (-2116079745)), (char) (C0418.m1516046D046D046D() ^ 1672317492))).getMethod(C0441.m1559040F040F040F("ifxLtu}{]}~poz", (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0418.m1516046D046D046D() ^ 1672317493)), new Class[0]).invoke(this.f242204490449, new Object[0])).read(this.f2420044904490449);
                if (i != -1) {
                    return ApduCommand.parse(ArraysKt.copyOfRange(this.f2420044904490449, 0, i));
                }
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (Exception e2) {
            if ((e2 instanceof IOException) || (e2 instanceof SocketTimeoutException)) {
                throw new SeosResourceException(C0441.m1559040F040F040F("Ityof!nnr\u001dn`[]\u0018]hda\u0013e`SZSa", (char) (C0418.m1516046D046D046D() ^ 1672317512), (char) (C0419.m1520046D046D046D() ^ 402053592)), e2);
            }
            throw e2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.SeosResourceException */
    public void write(ApduResult apduResult) throws Throwable {
        Intrinsics.checkParameterIsNotNull(apduResult, C0441.m1557040F040F040F040F("\u0010\u000e\"\u0010", (char) (C0420.m1522046D046D() ^ 831682868), (char) (C0419.m1520046D046D046D() ^ 402053459), (char) (C0420.m1522046D046D() ^ 831682820)));
        try {
            try {
                ((OutputStream) Class.forName(C0441.m1559040F040F040F("u:_lkP5/\u001fr\u0013#\u0017\u0007\u001a", (char) (C0421.m1523046D046D046D046D() ^ (-2116079841)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)))).getMethod(C0441.m1559040F040F040F("\n\t\u0019t\u001c\u001c\u0019\u001f\u001f~! \u0014\u0011\u001e", (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0419.m1520046D046D046D() ^ 402053586)), new Class[0]).invoke(this.f242204490449, new Object[0])).write(apduResult.toBytes());
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (IOException e2) {
            throw new SeosResourceException(C0441.m1557040F040F040F040F("1p!$\b\u0018@B7{$\u000b^{i\u0018y^[7\u007f\rj\u0015\u0013", (char) (C0420.m1522046D046D() ^ 831682952), (char) (C0418.m1516046D046D046D() ^ 1672317606), (char) (C0419.m1520046D046D046D() ^ 402053598)), e2);
        }
    }
}
