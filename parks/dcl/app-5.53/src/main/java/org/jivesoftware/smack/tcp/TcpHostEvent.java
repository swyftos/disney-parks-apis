package org.jivesoftware.smack.tcp;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.fsm.ConnectionStateEvent;
import org.jivesoftware.smack.fsm.State;
import org.jivesoftware.smack.tcp.rce.Rfc6120TcpRemoteConnectionEndpoint;
import org.jivesoftware.smack.util.rce.RemoteConnectionEndpoint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class TcpHostEvent extends ConnectionStateEvent.DetailedTransitionIntoInformation {
    protected final RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> address;

    protected TcpHostEvent(State state, RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling) {
        super(state);
        this.address = inetSocketAddressCoupling;
    }

    public RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> getAddress() {
        return this.address;
    }

    @Override // org.jivesoftware.smack.fsm.ConnectionStateEvent
    public String toString() {
        return super.toString() + ": " + this.address;
    }

    public static final class ConnectingToHostEvent extends TcpHostEvent {
        ConnectingToHostEvent(State state, RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling) {
            super(state, inetSocketAddressCoupling);
        }
    }

    public static final class ConnectedToHostEvent extends TcpHostEvent {
        private final boolean connectionEstablishedImmediately;

        ConnectedToHostEvent(State state, RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling, boolean z) {
            super(state, inetSocketAddressCoupling);
            this.connectionEstablishedImmediately = z;
        }

        @Override // org.jivesoftware.smack.tcp.TcpHostEvent, org.jivesoftware.smack.fsm.ConnectionStateEvent
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(this.connectionEstablishedImmediately ? HttpUrl.FRAGMENT_ENCODE_SET : " not");
            sb.append(" connected immediately");
            return sb.toString();
        }
    }

    public static final class ConnectionToHostFailedEvent extends TcpHostEvent {
        private final IOException ioException;

        ConnectionToHostFailedEvent(State state, RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling, IOException iOException) {
            super(state, inetSocketAddressCoupling);
            this.ioException = iOException;
        }

        @Override // org.jivesoftware.smack.tcp.TcpHostEvent, org.jivesoftware.smack.fsm.ConnectionStateEvent
        public String toString() {
            return super.toString() + this.ioException;
        }
    }
}
