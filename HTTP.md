# HTTP & TCP/IP

## Description

Minimalistic TodoApp using Sockets


## HTTP
https://www.cloudflare.com/learning/ddos/glossary/hypertext-transfer-protocol-http/

https://datatracker.ietf.org/doc/html/rfc2616 (Spec)

#### What is it?

Hypertext Transfer Protocol(HTTP)

It is a generic, stateless, protocol which can be used for many tasks beyond it's use for hypertext,
such as name servers and distributed object management systems.

**Hypertext:** refers to links that connect web pages to one another, either within a single website or between websites. Links are a fundamental aspect of the Web.

**Stateless:** A stateless protocol is a communication protocol in which the receiver(server) must not retain session state from previous requests.

#### What does it do?
- Hypertext Transfer Protocol(HTTP) is an application layer protocol designed to transfer information between networked devices and runs on top of other layers of the network protocol stack.

- A typical flow over HTTP involves a client machine making a request to a server, which then sends a response message.

#### HTTP Request
- It's the way Internet Communications Platforms such as Web Browsers ask for the information they need to load a website
- Each HTTP Request made carries with it a series of encoded data that carries different types of information.
- Typically this includes:
  1. HTTP Version Type
  2. a URL
  3. an HTTP method
  4. HTTP request headers
  5. Optional HTTP body

#### HTTP Method(or HTTP verb)
https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Methods

- Indicates the action that the HTTP request expects from the queried server.
- 2 Most Common are: 'GET' and 'POST'.
  1. 'GET' request expects information back in return(typically in the form of a website)
  2. 'POST' request typically indicates that the client is submitting information to the web server(eg. form submission username/password etc.)

#### HTTP Request Headers

- HTTP headers contain text information stored in key/value pairs, and they are included in every HTTP request(and response). They communicate core information, like what browser the client is using and what data is being requested.

#### HTTP Request Body

- Body of a request is the part that contains the 'body' of information the request is transferring. The body of the HTTP request contains any information being submitted to the web server, such as a username & passowrd.

#### HTTP Response

##### What is it?

- What the web client receive from an internet server in answer to a HTTP request.
- These responses communicate valuable information based on what was asked for in the HTTP request.
- Typical response contains:
  1. an HTTP status code
  2. HTTP response headers
  3. optional HTTP body

#### HTTP Response Headers

- Much like an HTTP request, an HTTP response comes with headers that convey important information such as the language and the format of the data being sent in response body.

##### HTTP Status Codes

##### What is it?
- HTTP Status codes are 3-digit codes most often used to indicate whether an HTTP request has been successfully completed.
- They are broken into the following 5 blocks:
  1. 1xx Informational
  2. 2xx Success
  3. 3xx Redirection
  4. 4xx Client Error
  5. 5xx Server error


## TCP/IP (Transmission Control Protocol/Interner Protocol)

https://www.geeksforgeeks.org/computer-networks/tcp-ip-model/

https://www.techtarget.com/searchnetworking/definition/TCP-IP

#### What is it?

- It's a suite of communication protocols used to interconnect network devices on the internet. TCP/IP is also used as a communications protocol in private computer network(intranet or extranet).
- It has four layers: Application, Transport, Network/Internet and Network Access.

#### What does it do?

- One of its main goals is to make sure that the data sent by the sender arrives safely and correctly at the receiver’s end. To do this, the data is broken down into smaller parts called packets before being sent. These packets travel separately and are reassembled in the correct order when they reach the destination.
- It functions as an abstraction layer between internet applications and the routing and switching fabric.
- It basically specifies how data is exchanged over the internet by providing end-to-end communications that identify how it should be broken into packets, addressed, transmitted, routed and received at the destination.
- TCP/IP requires little central management and is designed to make networks reliable with the ability to recover automatically from the failure of any device on the network.

#### How are TCP & IP different?
##### TCP
- Ensures reliable and orderly delivery of packets across networks.
- TCP is a higher-level smart communications protocol that still uses IP as a way to transport data packets, but it also connects computers, applications, web pages and web servers.
- TCP understands holistically the entire stream of data that these assets require to operate and it ensures the entire volume of data needed is sent the first time.
- TCP also defines how applications can create channels of communication across a network.
- It manages how a message is assembled into smaller packets before they're transmitted over the internet and reassembled in the right order at the destination address.
- TCP operates at layer 4, or the transport layer, of the OSI(Open Systems Interconnection) Model.
- TCP is a connection-oriented protocol, which means it establishes a connection between the sender and the receiver before delivering data to ensure reliable delivery.
- As it does its work, TCP can also control the size and flow rate of data. It ensures that networks are free of any congestion that could block the receipt of data. An example is an application that wants to send a large amount of data over the internet. If the application only used IP, the data would have to be broken into multiple IP packets. This would require multiple requests to send and receive data, as IP requests are issued per packet.
- With TCP, only a single request to send an entire data stream is needed; TCP handles the rest.
- TCP runs checks to ensure data is delivered. It can detect problems that arise in IP and request retransmissions of any data packets that are lost.
- TCP can reorganize packets so they're transmitted in the proper order. This minimizes network congestion by preventing network bottlenecks caused by out-of-order packet delivery.

##### IP
- Is a low level internet protocol that facilitates data communications over the internet
- Delivers packets of data that consist of a header, which contains routing information, such as the source and destination of the data and the data payload itself.
- It defines how to address and route each packet to ensure it reaches the right destination. Each gateway computer on the network checks this IP address to determine where to forward the message.
- IP is limited by the amount of data it can send. The maximum size of a single IP data packet, which contains both the header and the data, is between 20-24 bytes. This means that longer strings of data must be broken into multiple data packets that have to be sent independently and then reorganized into the correct order.
- It provides the mechanism for delivering data from one network node to another.
- IP operates at Layer 3, or network access layer, of the OSI model.
- IP is a connection-less protocol, which means it doesn't guarantee delivery nor does it provide error checking and correction.

#### Other components in a TCP/IP network

- Other components present in TCP/IP include subnet masks, network address translation(NAT) etc.
- Common TCP/IP protocols include:
  1. Hypertext Transfer Protocol(HTTP). HTTP handles communication between a web server and a web browser.
  2. HTTP Secure(HTTPS). HTTP Secure handles secure communications between a web server and a web browser.
  3. File Transfer Protocol(FTP). Handles transmission of files between computers.
  4. Domain name system(DNS). DNS translates domain names into IP addresses.
  5. Simple mail transfer protocol(SMTP) is used for email communications and is responsible for the transmission of emails between mail servers.
  6. User Datagram Protocols. UDP is a connectionless protocol that offers faster but less dependable data delivery. It's widely used in real-time applications such as video streaming and online gaming.

##### Subnet mask
- A subnet mask tells a computer, or other network device, what portion of the IP address is used to represent the network and what part is used to represent hosts, or other computers, on the network.

##### NAT
- A NAT is the virtualization of IP addresses. It helps improve security and decrease the number of IP Addresses an organization needs.

#### How does TCP/IP work?
- TCP/IP uses the client/server model of communication in which a user/machine -- client -- is provided a service, such as sending a webpage, by another computer -- a server -- in the network.
- Collectively, the TCP/IP suite of protocols is classified as stateless, which means each client request is considered new because it's unrelated to previous requests. Being stateless frees up network paths so they can be used continuously.
- The transport layer itself, however, is stateful. It transmits a single message and it's connection remains in place until all the packets in a message have been received and reassembled at the destination.

#### 4 Layers of the TCP/IP model.

##### 1. Application Layer
The Application Layer is the top layer of the TCP/IP model and the one closest to the user and it provides applications with standardized data exchange. This is where all the apps you use like web browsers, email clients, or file sharing tools connect to the network.

- It supports different protocols like HTTP, FTP, Post Office Protocol 3 (POP3), SMTP, DNS, Dynamic Host Configuration Protocol and SNMP.
- At the application layer, the payload is the actual application data.
- It acts like a bridge between your software (like Chrome, Gmail, or WhatsApp) and the lower layers of the network that actually send and receive data.
- It also manages things like data formatting, so both sender and receiver understand the data, encryption to keep data safe, and session management to keep track of ongoing connections.

##### 2. Transport Layer
The Transport Layer is responsible for maintaining end-to-end communications across the network,
making sure that data is sent reliably and in the correct order between devices. It checks that the data you send like a message, file, or video arrives safely and completely.

- TCP handles communications between hosts and provides flow control, multiplexing and reliability.
- The transport protocols include TCP and User Datagram Protocol (UDP), which is sometimes used instead of TCP for special purposes.
- It checks for errors, resends missing pieces, and keeps everything in order. On the other hand, UDP (User Datagram Protocol) is faster but doesn’t guarantee delivery useful for things like live video or online games where speed matters more than perfect accuracy.

##### 3. Internet Layer
The internet layer, also called the network layer, deals with packets and connects independent networks to transport the packets across network boundaries.

It's used for finding the best path for data to travel across different networks so it can reach the right destination. It works like a traffic controller, helping data packets move from one network to another until they reach the correct device.
- The network layer protocols are IP and Internet Control Message Protocol, which are used for error reporting.
- This layer uses the Internet Protocol (IP) to give every device a unique IP address, which helps identify where data should go.
- The main job of this layer is routing deciding the best way for data to travel.
- It also takes care of packet forwarding (moving data from one point to another), fragmentation (breaking large data into smaller parts), and addressing.

##### 4. Network Access Layer / Network Link Layer / Data Link Layer
The network link layer, also known as the network interface layer or data link layer, consists of protocols that operate only on a link -- the network component that interconnects nodes or hosts in the network. It's the bottom layer of the TCP/IP model.

It deals with the actual physical connection between devices on the same local network like computers connected by cables or communicating through Wi-FI.

- The protocols in this lowest layer include Ethernet for local area networks and Address Resolution Protocol.
- This layer makes sure that data can travel over the hardware, such as wires, switches, or wireless signals.
- It also handles important tasks like using MAC addresses to identify devices, creating frames (the format used to send data over the physical link), and checking for basic errors during transmission.


#####
![img.png](img.png)

#### Uses of TCP/IP
TCP/IP can be used for the following tasks:
1. Remote login and interactive file transfer. TCP/IP provides remote login over the network for interactive file transfer to deliver email and webpages over the network.
2. Remote access to a file system. TCP/IP provides remote access to a server host's file system, enabling users to access and manage files stored on the server from a remote location.
3. Represents information flow. TCP/IP is used to represent how information changes form as it travels over a network from the concrete physical layer to the abstract application layer. It details the basic protocols, or methods of communication, at each layer as information passes through.
4. End-to-end data transmission. It outlines how end-to-end communications should be achieved by dividing data into packets, addressing them, transmitting them, routing them and receiving them at the destination.
5. Cloud computing. TCP/IP is used in cloud computing to facilitate communication between cloud-based services, applications and virtual machines. TCP/IP ensures that cloud resources and clients communicate reliably and securely across the internet.

#### Pros and Cons of TCP/IP
The advantages of using the TCP/IP model include the following:

- It helps establish a connection between different types of computers.
- It works independently of the OS.
- TCP/IP supports many routing protocols.
- It uses a client-server architecture that's highly scalable.
- TCP/IP can be operated independently.
- It supports several routing protocols.
- It's lightweight and doesn't place unnecessary strain on a network or computer.

The disadvantages of TCP/IP include the following:

- It's complicated to set up and manage.
- The transport layer doesn't guarantee the delivery of packets.
- It isn't easy to replace protocols in TCP/IP.
- It doesn't clearly separate the concepts of services, interfaces and protocols, so it isn't suitable for describing new technologies in new networks.
- It's especially vulnerable to synchronization attacks, which are a type of denial-of-service attack in which a bad actor uses TCP/IP.

#### TCP/IP model vs. OSI model
TCP/IP and OSI are the most widely used communication networking protocols. The main difference between the two models is that OSI is a conceptual model that isn't practically used for communication. Rather, it defines how applications can communicate over a network. TCP/IP, on the other hand, is a practical execution that's widely used to establish links and network interaction.

The TCP/IP protocols lay out standards on which the internet was created, while the OSI model provides guidelines on how communication must be done. Therefore, TCP/IP is a more practical model.

The TCP/IP and OSI models have similarities and differences. The main similarity is in the way they're constructed to both use layers, although TCP/IP consists of just four layers, while the OSI model consists of the following seven layers:


- Layer 7: the application layer, lets the user -- software or human -- interact with the application or network when the user wants to read messages, transfer files or engage in other network-related activities.
- Layer 6: the presentation layer, translates or formats data for the application layer based on the semantics or syntax that the app accepts.
- Layer 5: the session layer, sets up, coordinates and terminates conversations between apps.
- Layer 4: the transport layer, transfers data across a network and provides error-checking mechanisms and data flow controls.
- Layer 3: the network layer, moves data into and through other networks.
- Layer 2, the data link layer, handles problems that occur as a result of bit transmission errors.
- Layer 1: the physical layer, transports data using electrical, mechanical or procedural interfaces.

![img_1.png](img_1.png)

##### Similarities between OSI & TCP/IP models
The similarities between the TCP/IP model and the OSI model include the following:

- They're both logical models.
- They define networking standards.
- They divide the network communication process into layers.
- They provide frameworks for creating and executing networking standards and devices.
- They enable one manufacturer to make devices and network components that can coexist and work with the devices and components made by other manufacturers.

##### Differences between OSI & TCP/IP models


- TCP/IP uses just one layer -- the application layer -- to define the functionalities of the upper layers, while OSI uses three layers -- application, presentation and session.
- TCP/IP uses one layer -- the physical layer -- to define the functionalities of the bottom layers, while OSI uses two layers -- physical and data link.
- The TCP/IP header size is 20 bytes, while the OSI header is 5 bytes.
- TCP/IP is a protocol-oriented standard, whereas OSI is a generic model based on the functionalities of each layer.
- TCP/IP follows a horizontal approach, while OSI follows a vertical approach.
- In TCP/IP, the protocols were developed first and then the model. In OSI, the model was developed first and then the protocols in each layer were developed.
- TCP/IP helps establish a connection between different types of computers, whereas OSI helps standardize routers, switches, motherboards and other hardware.



#### Packet
https://www.cloudflare.com/learning/network-layer/what-is-a-packet/

- A packet is a small segment of a larger message.
- Suppose Alice is writing a letter to Bob, but Bob's mail slot is only wide enough to accept envelopes the size of a small index card. Instead of writing her letter on normal paper and then trying to stuff it through the mail slot, Alice divides her letter into much shorter sections, each a few words long, and writes these sections out on index cards. She delivers the group of cards to Bob, who puts them in order to read the whole message.

### Sockets

https://docs.oracle.com/javase/tutorial/networking/sockets/definition.html

#### What is it?

A socket is one endpoint of a two-way communication link between two programs running on the network. A socket is bound to a port number so that the TCP layer can identify the application that data is destined to be sent to.

An endpoint is a combination of an IP address and a port number. Every TCP connection can be uniquely identified by its two endpoints. That way you can have multiple connections between your host and the server.

#### What does it do?

#### ... 


