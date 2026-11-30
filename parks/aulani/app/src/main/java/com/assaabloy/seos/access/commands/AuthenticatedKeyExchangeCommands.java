package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.KeyNumber;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AuthenticatedKeyExchangeCommands {

    public static class NoTerminalPrivacy {
        public static Command<ψψϕψϕψψ> command(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
            return new AkeCommand(asymmetricAuthenticationKeyset, z);
        }
    }

    public static class ReverseTerminalPrivacy {
        public static Command<byte[]> cardCertificateExchangeForward(byte[] bArr, KeyNumber keyNumber, boolean z) {
            return new AkeInTerminalModeCertificateExchangeToCard(bArr, keyNumber, z);
        }

        public static Command<byte[]> cardEphemeralExchangeForward(byte[] bArr, KeyNumber keyNumber, boolean z) {
            return new AkeInTerminalModeEphemeralExchangeToCard(bArr, keyNumber, z);
        }

        public static Command<byte[]> terminalCertificateExchangeRequest(byte[] bArr, KeyNumber keyNumber, boolean z) {
            return new AkeInTerminalModeCertificateExchangeToTerminal(bArr, keyNumber, z);
        }

        public static Command<byte[]> terminalEphemeralExchangeRequest(KeyNumber keyNumber, boolean z) {
            return new AkeInTerminalModeEphemeralExchangeToTerminal(keyNumber, z);
        }

        public static Command<ψψϕψϕψψ> terminalSessionCryptoRequest(byte[] bArr, KeyNumber keyNumber, boolean z) {
            return new AkeInTerminalModeSessionCrypto(bArr, keyNumber, z);
        }
    }

    public static class TerminalPrivacy {
        public static Command<ψψϕψϕψψ> certificateExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z, byte[] bArr) {
            return new AkeWithPrivacyCertificateExchange(asymmetricAuthenticationKeyset, z, bArr);
        }

        public static Command<byte[]> ephemeralExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
            return new AkeWithPrivacyEphemeralExchange(asymmetricAuthenticationKeyset, z);
        }
    }
}
