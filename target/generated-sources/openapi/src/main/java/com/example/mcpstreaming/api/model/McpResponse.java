package com.example.mcpstreaming.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * McpResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T06:12:35.089070295Z[Etc/UTC]")
public class McpResponse {

  private String id;

  private String type;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime timestamp;

  private String requestId;

  private String status = "success";

  private Object result;

  private Boolean streamComplete = true;

  public McpResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public McpResponse(String requestId) {
    this.requestId = requestId;
  }

  public McpResponse id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Unique message identifier
   * @return id
  */
  
  @Schema(name = "id", description = "Unique message identifier", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public McpResponse type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Message type
   * @return type
  */
  
  @Schema(name = "type", description = "Message type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public McpResponse timestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Message timestamp
   * @return timestamp
  */
  @Valid 
  @Schema(name = "timestamp", description = "Message timestamp", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("timestamp")
  public OffsetDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public McpResponse requestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  /**
   * ID of the originating request
   * @return requestId
  */
  @NotNull 
  @Schema(name = "request_id", description = "ID of the originating request", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("request_id")
  public String getRequestId() {
    return requestId;
  }

  public void setRequestId(String requestId) {
    this.requestId = requestId;
  }

  public McpResponse status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Response status
   * @return status
  */
  
  @Schema(name = "status", description = "Response status", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public McpResponse result(Object result) {
    this.result = result;
    return this;
  }

  /**
   * Operation result data
   * @return result
  */
  
  @Schema(name = "result", description = "Operation result data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("result")
  public Object getResult() {
    return result;
  }

  public void setResult(Object result) {
    this.result = result;
  }

  public McpResponse streamComplete(Boolean streamComplete) {
    this.streamComplete = streamComplete;
    return this;
  }

  /**
   * Whether streaming is complete
   * @return streamComplete
  */
  
  @Schema(name = "stream_complete", description = "Whether streaming is complete", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("stream_complete")
  public Boolean getStreamComplete() {
    return streamComplete;
  }

  public void setStreamComplete(Boolean streamComplete) {
    this.streamComplete = streamComplete;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    McpResponse mcpResponse = (McpResponse) o;
    return Objects.equals(this.id, mcpResponse.id) &&
        Objects.equals(this.type, mcpResponse.type) &&
        Objects.equals(this.timestamp, mcpResponse.timestamp) &&
        Objects.equals(this.requestId, mcpResponse.requestId) &&
        Objects.equals(this.status, mcpResponse.status) &&
        Objects.equals(this.result, mcpResponse.result) &&
        Objects.equals(this.streamComplete, mcpResponse.streamComplete);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, timestamp, requestId, status, result, streamComplete);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class McpResponse {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    requestId: ").append(toIndentedString(requestId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    streamComplete: ").append(toIndentedString(streamComplete)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

