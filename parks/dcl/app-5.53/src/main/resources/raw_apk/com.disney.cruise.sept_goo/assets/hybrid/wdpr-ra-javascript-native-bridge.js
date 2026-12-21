/*
	Responsible for communication between the web page and a native app

	To create an instance of the native bridge:
		var nativeBridge = window.disney.nativeBridgeFactory.createNativeBridge();
*/
window.disney = window.disney || {};

window.disney.nativeBridge = function(options) {
	var READY_COMMAND_NAME = 'disneyRAWebViewBridgeReady';
	var ERROR_COMMAND_NAME = 'disneyRAWebViewBridgeError';
	var CLOSE_COMMAND_NAME = 'disneyRAWebViewBridgeClose';

	var messageQueue = [];
	var isProcessing = false;
	var q = {};

	var platform = options.platform;

	// Exposed interface of this module
	var service = {
		sendCustomMessage: sendCustomMessage,
		sendReadyMessage: sendReadyMessage,
		sendErrorMessage: sendErrorMessage,
		sendCloseMessage: sendCloseMessage
	};
	return service;

	// ------------------------------------------------------------

	function constructMessage(commandName, params, sendFailedCallback) {
		var JSONMessage = {
			commandName: commandName,
			params: params,
			sendFailedCallback: sendFailedCallback
		};
		return JSONMessage;
	}

	function processQueue() {
		if (isProcessing) {
			return;
		}
		isProcessing = true;
		setTimeout(processMessages, 0);
	}

	function processMessages() {
		var message = messageQueue.shift();
		if (message) {
			message = createCallback(message);

			transmitMessage(message);

			if (!messageQueue.length) {
				isProcessing = false;
			}
		}
	}

	function createCallback(message) {
		// The purpose is to create "chaining" of the native messages since they unfortunately
		// have to share a singular global callback. But this enables us to pass callbacks as functions vs strings.
		if (messageQueue.length) {
			window.disney.nativeBridge.callback = processMessages;
		} else {
			window.disney.nativeBridge.callback = function() {};
		}
		message.callback = 'disney.nativeBridge.callback';
		return message;
	}

	function transmitMessage(message) {
		if (message) {
			// Pull out the failed callback so it doesn't get sent to the native app
			var sendFailedCallback = message.sendFailedCallback || function() {};
			delete message.sendFailedCallback;

			if (platform === 'ios') {
				// iOS - looking for WKWebview injected handler
				if (typeof(window.webkit) !== 'undefined') {
					try {
						window.webkit.messageHandlers.disneyRAWebViewBridge.postMessage(message);
					} catch (e) {
						console.logRAError && console.logRAError('iOS disneyRAWebViewBridge send failed: ', message);
						sendFailedCallback(message.commandName, message.params, e);
					}
				} else {
					var error = new Error('Could not find window.webkit');
					sendFailedCallback(message.commandName, message.params, error);
				}
			} else if (platform === 'android') {
				// Android
				try {
					window.disneyRAWebViewBridge.postMessage(message.commandName,
						JSON.stringify(message.params), message.callback);
				} catch (e) {
					console.logRAError && console.logRAError('Android disneyRAWebViewBridge send failed', message);
					sendFailedCallback(message.commandName, message.params, e);
				}
			}
		}
	}

	function sendMessage(message) {
		messageQueue.push(message);
		processQueue();
	}

	// Public Methods
	/*
		Sends a custom message to the native app.

		Parameter:
			commandName: The identifier for the message
			params: A JSON object of keys and values
			sendFailedCallback: A closure that will be invoked if he message fails to send.
				It will have 3 parameters: commandName, params, error
	*/
	function sendCustomMessage(commandName, params, sendFailedCallback) {
		var message = constructMessage(commandName, params, sendFailedCallback);
		sendMessage(message);
	}

	/*
		Sends a ready message to the native app.
		This message is used to inform the native app that the web page is ready to receive commands

		Parameter:
			params: A JSON object of keys and values
			sendFailedCallback: A closure that will be invoked if he message fails to send.
				It will have 3 parameters: commandName, params, error
	*/
	function sendReadyMessage(params, sendFailedCallback) {
		var message = constructMessage(READY_COMMAND_NAME, params, sendFailedCallback);
		sendMessage(message);
	}

	/*
		Sends an error message to the native app.
		This message is used to inform the native app that an error occurred on the web page.

		Parameter:
			params: A JSON object of keys and values
			sendFailedCallback: A closure that will be invoked if he message fails to send.
				It will have 3 parameters: commandName, params, error
	*/
	function sendErrorMessage(params, sendFailedCallback) {
		var message = constructMessage(ERROR_COMMAND_NAME, params, sendFailedCallback);
		sendMessage(message);
	}

	/*
		Sends a close message to the native app.
		This message is used to inform the native app that the web page should be closed.

		Parameter:
			params: A JSON object of keys and values
			sendFailedCallback: A closure that will be invoked if he message fails to send.
				It will have 3 parameters: commandName, params, error
	*/
	function sendCloseMessage(params, sendFailedCallback) {
		var message = constructMessage(CLOSE_COMMAND_NAME, params, sendFailedCallback);
		sendMessage(message);
	}

};

// User agent and client detection
(function() {

  var DISNEY_USER_AGENT_PREFIX = 'DisneyRAWebView';
  var DISNEY_IOS_USER_AGENT = DISNEY_USER_AGENT_PREFIX + '/iOS';
  var DISNEY_ANDROID_USER_AGENT = DISNEY_USER_AGENT_PREFIX + '/Android';

  function getUserAgent() {
    return window.navigator.userAgent;
  }

  window.disney.getUserAgent = getUserAgent;

  var userAgent = getUserAgent();
  window.disney.device = {
    platform: {
      ios: userAgent.indexOf(DISNEY_IOS_USER_AGENT) !== -1,
      android: userAgent.indexOf(DISNEY_ANDROID_USER_AGENT) !== -1
    },
    embedded: userAgent.indexOf(DISNEY_USER_AGENT_PREFIX) !== -1
  };
})();

window.disney.nativeBridgeFactory =
(function() {
	var USER_AGENT_MATCH = 'DisneyRAWebView\/([^\s]+)';
	var __originalConsole = window.console;

	function createNativeBridge() {
		var matches = window.disney.getUserAgent().match(USER_AGENT_MATCH);
		var platform;
		if (matches && matches.length > 1) {
			platform = matches[1].trim().lowercase();
		}
		var nativeBridge = new window.disney.nativeBridge({ platform: platform });

		//Core plugins
		window.disney.plugins.logger(nativeBridge, __originalConsole);

		return nativeBridge;
	}

	return {
		createNativeBridge: createNativeBridge
	};
})();

// Logger Plugin Overrides the console

(function() {
    window.disney = window.disney || {};
    window.disney.plugins = window.disney.plugins || {};
    window.disney.plugins.logger = function(nativeBridge, console) {
        var nativeLoggerEnabled = window.disney.device.platform.ios;

        // Enable Native logging
        console.enableNativeLog = function(value) {
            nativeLoggerEnabled = value;
        };

        // Log RA JS Native Bridge errors to prevent calling bridge again.
        console.logRAError = function() {
            nativeLoggerEnabled = false;
            console.log.apply(arguments);
            nativeLoggerEnabled = true;
        };

        // Intercepts the console methods and if native logger is enabled,
        // send the custom message using native bridge
        // LoggerPlugin is the plugin id and log is the handler registered in the native app.
        function intercept(method) {
            var original = console[method];
            console[method] = function() {
                var args = [].slice.call(arguments);
                if (nativeLoggerEnabled) {
                    nativeBridge.sendCustomMessage('LoggerPlugin.log', {
                        level: method,
                        args: args
                    });
                }
                original.apply(console, args);
            };
        }
        // Iterate through all the methods in console except custom Functions
        // and intercepts the method
        for (var method in console) {
            if (console.hasOwnProperty(method)) {
                if (method !== 'enableNativeLog' && method !== 'logRAError' && typeof(console[method] === 'function')) {
                    intercept(method);
                }
            }
        }
    };
})();

