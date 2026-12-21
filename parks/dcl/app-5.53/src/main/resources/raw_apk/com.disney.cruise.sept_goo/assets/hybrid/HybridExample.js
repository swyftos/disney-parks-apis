var nativeBridge = window.disney.nativeBridgeFactory.createNativeBridge();
nativeBridge.sendReadyMessage();

window.ReservationPlugin = window.ReservationPlugin || {};
window.ReservationPlugin.reservationCallback = function (message) {
    document.getElementById('reservationOutput').innerHTML = document.getElementById('reservationOutput').innerHTML + message;
};

$(document).ready(function(){
                  
                  // Set user agent
                  $('#userAgent').html(navigator.userAgent);
                  
                  // Reservation Plugin
                  //
                  nativeBridge.sendCustomMessage('ReservationPlugin.createReservation', {});
                  
                  // success button click
                  //
                  $('#readyHandlerBtn').on('click', function (e) {
                                           
                                           nativeBridge.sendCustomMessage(
                                                                                              'JourneyToolAddOnPlugin.sendSuccessMessage',
                                                                                              {
                                                                                              "conversationId": "1234567890",
                                                                                              "correlationId": "f4d9b356-e124-44f5-98bb-c6ea4170ed49",
                                                                                              "webFlowId": "Commerce.ModifiyStateroom",
                                                                                              "success": {
                                                                                              "message": "stateroom modified successfully"
                                                                                              
                                                                                              },
                                                                                              "errors": null
                                                                                              
                                                                                              });
                                           
                                           e.preventDefault();
                                           });
                  
                  // error button click
                  //
                  $('#errorHandlerBtn').on('click', function (e) {
                                           
                                           nativeBridge.sendErrorMessage({
                                                                         "conversationId": "1234567890",
                                                                         "correlationId": "f4d9b356-e124-44f5-98bb-c6ea4170ed49",
                                                                         "webFlowId": "Commerce.ModifiyStateroom",
                                                                         "success": null,
                                                                         "errors": [
                                                                                    {
                                                                                    "errorCode": "FAILED_TO_CANCEL_ACTIVITY_BOOKING",
                                                                                    "errorType": "WARNING",
                                                                                    "messageTitle": "Something Went Wrong",
                                                                                    "message": "Please try again later"
                                                                                    
                                                                                    }
                                                                                    ]
                                                                         
                                                                         });
                                           
                                           e.preventDefault();
                                           });
                  
                  });