package org.jivesoftware.smack.tcp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.SmackReactor;
import org.jivesoftware.smack.c2s.internal.ModularXmppClientToServerConnectionInternal;
import org.jivesoftware.smack.fsm.StateTransitionResult;
import org.jivesoftware.smack.tcp.rce.Rfc6120TcpRemoteConnectionEndpoint;
import org.jivesoftware.smack.util.Async;
import org.jivesoftware.smack.util.rce.RemoteConnectionEndpoint;
import org.jivesoftware.smack.util.rce.RemoteConnectionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class ConnectionAttemptState {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean connected;
    Rfc6120TcpRemoteConnectionEndpoint connectionEndpoint;
    final Iterator<Rfc6120TcpRemoteConnectionEndpoint> connectionEndpointIterator;
    SmackException.EndpointConnectionException connectionException;
    final List<RemoteConnectionException<?>> connectionExceptions;
    private final ModularXmppClientToServerConnectionInternal connectionInternal;
    long deadline;
    private final XmppTcpTransportModule.XmppTcpNioTransport.DiscoveredTcpEndpoints discoveredEndpoints;
    private final XmppTcpTransportModule.EstablishingTcpConnectionState establishingTcpConnectionState;
    Iterator<? extends InetAddress> inetAddressIterator;
    final SocketChannel socketChannel;

    ConnectionAttemptState(ModularXmppClientToServerConnectionInternal modularXmppClientToServerConnectionInternal, XmppTcpTransportModule.XmppTcpNioTransport.DiscoveredTcpEndpoints discoveredTcpEndpoints, XmppTcpTransportModule.EstablishingTcpConnectionState establishingTcpConnectionState) throws IOException {
        this.connectionInternal = modularXmppClientToServerConnectionInternal;
        this.discoveredEndpoints = discoveredTcpEndpoints;
        this.establishingTcpConnectionState = establishingTcpConnectionState;
        SocketChannel socketChannelOpen = SocketChannel.open();
        this.socketChannel = socketChannelOpen;
        socketChannelOpen.configureBlocking(false);
        List<RCE> list = discoveredTcpEndpoints.result.discoveredRemoteConnectionEndpoints;
        this.connectionEndpointIterator = list.iterator();
        this.connectionExceptions = new ArrayList(list.size());
    }

    StateTransitionResult.Failure establishTcpConnection() throws InterruptedException {
        boolean z;
        establishTcpConnection(nextAddress());
        synchronized (this) {
            while (true) {
                try {
                    z = this.connected;
                    if (z || this.connectionException != null) {
                        break;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = this.deadline;
                    if (jCurrentTimeMillis >= j) {
                        return new StateTransitionResult.FailureCausedByTimeout("Timeout waiting to establish connection");
                    }
                    wait(j - jCurrentTimeMillis);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                return null;
            }
            return new StateTransitionResult.FailureCausedByException(this.connectionException);
        }
    }

    private void establishTcpConnection(final RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling) {
        this.connectionInternal.invokeConnectionStateMachineListener(new TcpHostEvent.ConnectingToHostEvent(this.establishingTcpConnectionState, inetSocketAddressCoupling));
        InetSocketAddress inetSocketAddress = inetSocketAddressCoupling.getInetSocketAddress();
        this.deadline = System.currentTimeMillis() + this.connectionInternal.connection.getReplyTimeout();
        try {
            boolean zConnect = this.socketChannel.connect(inetSocketAddress);
            this.connected = zConnect;
            if (zConnect) {
                this.connectionInternal.invokeConnectionStateMachineListener(new TcpHostEvent.ConnectedToHostEvent(this.establishingTcpConnectionState, inetSocketAddressCoupling, true));
                synchronized (this) {
                    notifyAll();
                }
                return;
            }
            try {
                this.connectionInternal.registerWithSelector(this.socketChannel, 8, new SmackReactor.ChannelSelectedCallback() { // from class: org.jivesoftware.smack.tcp.ConnectionAttemptState$$ExternalSyntheticLambda0
                    @Override // org.jivesoftware.smack.SmackReactor.ChannelSelectedCallback
                    public final void onChannelSelected(SelectableChannel selectableChannel, SelectionKey selectionKey) {
                        ConnectionAttemptState.$r8$lambda$8qOmixx2v_WLfFP9GQq00sgEEJA(this.f$0, inetSocketAddressCoupling, selectableChannel, selectionKey);
                    }
                });
            } catch (ClosedChannelException e) {
                onIOExceptionWhenEstablishingTcpConnection(e, inetSocketAddressCoupling);
            }
        } catch (IOException e2) {
            onIOExceptionWhenEstablishingTcpConnection(e2, inetSocketAddressCoupling);
        }
    }

    public static /* synthetic */ void $r8$lambda$8qOmixx2v_WLfFP9GQq00sgEEJA(final ConnectionAttemptState connectionAttemptState, final RemoteConnectionEndpoint.InetSocketAddressCoupling inetSocketAddressCoupling, SelectableChannel selectableChannel, SelectionKey selectionKey) {
        connectionAttemptState.getClass();
        try {
            if (!((SocketChannel) selectableChannel).finishConnect()) {
                Async.go(new Runnable() { // from class: org.jivesoftware.smack.tcp.ConnectionAttemptState$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectionAttemptState.m737$r8$lambda$70u4OXLFgPNvhiWEhd08tc5gdU(this.f$0, inetSocketAddressCoupling);
                    }
                });
                return;
            }
            connectionAttemptState.connectionInternal.invokeConnectionStateMachineListener(new TcpHostEvent.ConnectedToHostEvent(connectionAttemptState.establishingTcpConnectionState, inetSocketAddressCoupling, false));
            connectionAttemptState.connected = true;
            synchronized (connectionAttemptState) {
                connectionAttemptState.notifyAll();
            }
        } catch (IOException e) {
            Async.go(new Runnable() { // from class: org.jivesoftware.smack.tcp.ConnectionAttemptState$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onIOExceptionWhenEstablishingTcpConnection(e, inetSocketAddressCoupling);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$70u4OXLFgPNvhiWEhd08tc5gd-U, reason: not valid java name */
    public static /* synthetic */ void m737$r8$lambda$70u4OXLFgPNvhiWEhd08tc5gdU(ConnectionAttemptState connectionAttemptState, RemoteConnectionEndpoint.InetSocketAddressCoupling inetSocketAddressCoupling) {
        connectionAttemptState.getClass();
        connectionAttemptState.onIOExceptionWhenEstablishingTcpConnection(new IOException("finishConnect() failed"), inetSocketAddressCoupling);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onIOExceptionWhenEstablishingTcpConnection(IOException iOException, RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCoupling) {
        RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> inetSocketAddressCouplingNextAddress = nextAddress();
        if (inetSocketAddressCouplingNextAddress == null) {
            this.connectionException = SmackException.EndpointConnectionException.from(this.discoveredEndpoints.result.lookupFailures, this.connectionExceptions);
            synchronized (this) {
                notifyAll();
            }
        } else {
            this.connectionExceptions.add(new RemoteConnectionException<>(inetSocketAddressCoupling, iOException));
            this.connectionInternal.invokeConnectionStateMachineListener(new TcpHostEvent.ConnectionToHostFailedEvent(this.establishingTcpConnectionState, inetSocketAddressCouplingNextAddress, iOException));
            establishTcpConnection(inetSocketAddressCouplingNextAddress);
        }
    }

    private RemoteConnectionEndpoint.InetSocketAddressCoupling<Rfc6120TcpRemoteConnectionEndpoint> nextAddress() {
        Iterator<? extends InetAddress> it = this.inetAddressIterator;
        if (it == null || !it.hasNext()) {
            if (!this.connectionEndpointIterator.hasNext()) {
                return null;
            }
            Rfc6120TcpRemoteConnectionEndpoint next = this.connectionEndpointIterator.next();
            this.connectionEndpoint = next;
            this.inetAddressIterator = next.getInetAddresses().iterator();
        }
        return new RemoteConnectionEndpoint.InetSocketAddressCoupling<>(this.connectionEndpoint, this.inetAddressIterator.next());
    }
}
