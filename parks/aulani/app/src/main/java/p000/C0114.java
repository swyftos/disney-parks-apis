package p000;

import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.commands.CommandResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςςήςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0114 {

    /* JADX INFO: renamed from: ВВ04120412041204120412, reason: contains not printable characters */
    private static final Logger f47304120412041204120412 = LoggerFactory.getLogger((Class<?>) C0114.class);

    private C0114() {
    }

    /* JADX INFO: renamed from: ЪЪ042AЪ042AЪЪ, reason: contains not printable characters */
    public static void m726042A042A(CommandResult commandResult, String str) {
        if (commandResult.status() == CommandResult.Status.FAILED) {
            throw new SecureElementException(str + C0441.m1559040F040F040F("2(Q}!N-a_\u0012\u001f1\u0013L\u0002\tXk\u0012\u0012>\u001b\\8u", (char) (C0419.m1520046D046D046D() ^ 402053549), (char) (C0418.m1516046D046D046D() ^ 1672317500)) + commandResult.statusWord(), commandResult.statusWord());
        }
    }
}
